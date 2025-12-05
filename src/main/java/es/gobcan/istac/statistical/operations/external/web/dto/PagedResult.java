package es.gobcan.istac.statistical.operations.external.web.dto;

import java.util.List;

public class PagedResult<T> {

    private List<T> values;       // content of page
    private int page;             // number of page
    private int size;             // pageSize
    private long totalRows;       // total elements in BBDD
    private int totalPages;       // Total pages

    public PagedResult(List<T> values, int page, int size, long totalRows) {
        this.values = values;
        this.page = page;
        this.size = size;
        this.totalRows = totalRows;

        this.totalPages = (int) Math.ceil((double) totalRows / size);
    }

    public List<T> getValues() {
        return values;
    }

    public int getPage() {
        return page;
    }

    public int getSize() {
        return size;
    }

    public long getTotalRows() {
        return totalRows;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public boolean isFirst() {
        return page == 0;
    }

    public boolean isLast() {
        return page == (totalPages - 1);
    }

    public boolean hasNext() {
        return page < (totalPages - 1);
    }

    public boolean hasPrevious() {
        return page > 0;
    }
}
