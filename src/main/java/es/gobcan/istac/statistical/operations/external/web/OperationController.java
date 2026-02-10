package es.gobcan.istac.statistical.operations.external.web;

import java.lang.invoke.MethodHandles;
import java.util.List;
import java.util.Optional;

import org.siemac.metamac.rest.common.v1_0.domain.Resource;
import org.siemac.metamac.statistical_resources.rest.common.v1_0.domain.Collections;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import es.gobcan.istac.statistical.operations.external.service.HtmlService;
import es.gobcan.istac.statistical.operations.external.service.MetadataService;
import es.gobcan.istac.statistical.operations.external.service.OperationService;
import es.gobcan.istac.statistical.operations.external.service.SrmService;
import es.gobcan.istac.statistical.operations.external.service.StatisticalResourcesService;
import es.gobcan.istac.statistical.operations.external.web.dto.Category;
import es.gobcan.istac.statistical.operations.external.web.dto.Instance;
import es.gobcan.istac.statistical.operations.external.web.dto.Operation;
import es.gobcan.istac.statistical.operations.external.web.dto.PagedResult;
import es.gobcan.istac.statistical.operations.external.web.util.LanguageUtil;

@Controller
public class OperationController {

    private final Logger     log = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Autowired
    private OperationService operationService;

    @Autowired
    private SrmService       srmService;

    @Autowired
    private StatisticalResourcesService statisticalResourcesService;

    @Autowired
    private HtmlService      htmlService;

    @Autowired
    private MetadataService  metadataService;

    @Autowired
    private LanguageUtil     languageUtil;

    @GetMapping(value = {"", "/index.html"})
    public ModelAndView index() {
        log.debug("Operations");

        String defaultCategorySchemeUrn = metadataService.getDefaultCategorySchemeUrn();
        List<Category> categories = srmService.findVisibleCategoriesByCategoryScheme(defaultCategorySchemeUrn);

        ModelAndView model = new ModelAndView("pages/operations");
        model.addObject("headerHtml", htmlService.getHeaderHtml());
        model.addObject("footerHtml", htmlService.getFooterHtml());
        model.addObject("faviconUrl", metadataService.getFaviconUrl());
        model.addObject("categories", categories);
        return model;
    }

    @GetMapping("/operations/{operationId}")
    public ModelAndView operation(@PathVariable String operationId) {
        log.debug("Operation {}", operationId);
        Operation operation = operationService.findOperation(operationId);
        List<Resource> operationInstances = operationService.findOperationInstances(operationId);
        List<Resource> operationFamilies = operationService.findOperationFamilies(operationId);
        Collections operationCollections = statisticalResourcesService.findCollectionsByOperation(operation.getUrn());

        ModelAndView model = new ModelAndView("pages/operation");
        if (!operation.getDiffusionAndPublicationVisible()) {
            model.setStatus(HttpStatus.FORBIDDEN);
            return model;
        }
        model.addObject("operation", operation);
        model.addObject("instances", operationInstances);
        model.addObject("families", operationFamilies);
        model.addObject("collections", operationCollections.getCollections());
        model.addObject("keywords", htmlService.getMetaKeywords(operation));
        model.addObject("headerHtml", htmlService.getHeaderHtml());
        model.addObject("footerHtml", htmlService.getFooterHtml());
        return model;
    }

    @GetMapping("/operations/subject-area/{subjectNestedId:.+}")
    public ModelAndView subjectOperations(@PathVariable String subjectNestedId, @RequestParam(required = false) Boolean featured, @RequestParam(required = false) Boolean newness,
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {

        log.debug("Operations of subject area with nestedId: {}", subjectNestedId);

        String categorySchemeUrn = metadataService.getDefaultCategorySchemeUrn();

        PagedResult<Resource> operations = operationService.findBySubjectAreaAndChildren(subjectNestedId, categorySchemeUrn, featured, newness, page, size);

        List<Category> categories = srmService.findCategoriesByCategoryScheme(categorySchemeUrn);
        Optional<Category> category = categories.stream().filter(c -> c.getNestedId().equals(subjectNestedId)).findFirst();

        ModelAndView model = new ModelAndView("pages/subject-area-operations");

        model.addObject("operations", operations.getValues());
        model.addObject("page", operations.getPage());
        model.addObject("size", operations.getSize());
        model.addObject("totalPages", operations.getTotalPages());
        model.addObject("totalElements", operations.getTotalRows());
        model.addObject("category", category.orElse(null));
        model.addObject("headerHtml", htmlService.getHeaderHtml());
        model.addObject("footerHtml", htmlService.getFooterHtml());

        return model;
    }

    @GetMapping("/operations/{operationId}/instances/{instanceId}")
    public ModelAndView operationInstance(@PathVariable String operationId, @PathVariable String instanceId) {
        log.debug("Instance {} of operation {}", instanceId, operationId);
        Operation operation = operationService.findOperation(operationId);
        Instance operationInstance = null;
        if (operation.getDiffusionAndPublicationVisible()) {
            operationInstance = operationService.findOperationInstance(operationId, instanceId);
        }

        ModelAndView model = new ModelAndView("pages/instance");
        if (operationInstance == null) {
            model.setStatus(HttpStatus.FORBIDDEN);
            return model;
        }
        model.addObject("instance", operationInstance);
        model.addObject("operation", operation);
        model.addObject("keywords", htmlService.getMetaKeywords(operationInstance));
        model.addObject("headerHtml", htmlService.getHeaderHtml());
        model.addObject("footerHtml", htmlService.getFooterHtml());
        return model;
    }
}
