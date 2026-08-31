import { useState, useCallback } from 'react';

export default function usePagination(initialPage = 0, initialSize = 10) {
  const [page, setPage] = useState(initialPage);
  const [size, setSize] = useState(initialSize);
  const [totalPages, setTotalPages] = useState(0);
  const [totalElements, setTotalElements] = useState(0);

  const nextPage = useCallback(() => {
    setPage((p) => (p + 1 < totalPages ? p + 1 : p));
  }, [totalPages]);

  const prevPage = useCallback(() => {
    setPage((p) => (p > 0 ? p - 1 : 0));
  }, []);

  const goToPage = useCallback((p) => {
    if (p >= 0 && p < totalPages) setPage(p);
  }, [totalPages]);

  const updateFromResponse = useCallback((pageData) => {
    if (!pageData) return;
    setTotalPages(pageData.totalPages || 0);
    setTotalElements(pageData.totalElements || 0);
    if (typeof pageData.page === 'number') setPage(pageData.page);
  }, []);

  const reset = useCallback(() => {
    setPage(0);
    setTotalPages(0);
    setTotalElements(0);
  }, []);

  return {
    page, size, totalPages, totalElements,
    setPage, setSize, nextPage, prevPage, goToPage, updateFromResponse, reset,
  };
}
