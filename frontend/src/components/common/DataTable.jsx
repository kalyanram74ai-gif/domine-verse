import { useState } from 'react';
import './DataTable.css';

const DataTable = ({
  columns = [],
  data = [],
  loading = false,
  emptyMessage = 'No data available',
  onRowClick,
  selectable = false,
  onSelectionChange,
  page = 0,
  totalPages = 1,
  onPageChange,
  sortBy,
  sortDir,
  onSort,
}) => {
  const [selected, setSelected] = useState(new Set());

  const toggleSelect = (id) => {
    const next = new Set(selected);
    if (next.has(id)) next.delete(id);
    else next.add(id);
    setSelected(next);
    if (onSelectionChange) onSelectionChange(Array.from(next));
  };

  const toggleAll = () => {
    if (selected.size === data.length) {
      setSelected(new Set());
      if (onSelectionChange) onSelectionChange([]);
    } else {
      const all = new Set(data.map((r) => r.id));
      setSelected(all);
      if (onSelectionChange) onSelectionChange(Array.from(all));
    }
  };

  if (loading) {
    return (
      <div className="dt-loading">
        <div className="spinner" />
        <p>Loading data...</p>
      </div>
    );
  }

  return (
    <div className="dt-wrapper">
      <div className="dt-scroll">
        <table className="dt-table">
          <thead>
            <tr>
              {selectable && (
                <th className="dt-check">
                  <input type="checkbox" checked={selected.size === data.length && data.length > 0} onChange={toggleAll} />
                </th>
              )}
              {columns.map((col) => (
                <th
                  key={col.key}
                  className={col.sortable ? 'dt-sortable' : ''}
                  onClick={() => col.sortable && onSort && onSort(col.key)}
                >
                  {col.label}
                  {sortBy === col.key && <span className="dt-sort-icon">{sortDir === 'asc' ? ' ▲' : ' ▼'}</span>}
                </th>
              ))}
            </tr>
          </thead>
          <tbody>
            {data.length === 0 ? (
              <tr>
                <td colSpan={columns.length + (selectable ? 1 : 0)} className="dt-empty">
                  {emptyMessage}
                </td>
              </tr>
            ) : (
              data.map((row) => (
                <tr key={row.id} onClick={() => onRowClick && onRowClick(row)} className={onRowClick ? 'dt-clickable' : ''}>
                  {selectable && (
                    <td className="dt-check" onClick={(e) => e.stopPropagation()}>
                      <input type="checkbox" checked={selected.has(row.id)} onChange={() => toggleSelect(row.id)} />
                    </td>
                  )}
                  {columns.map((col) => (
                    <td key={col.key}>
                      {col.render ? col.render(row[col.key], row) : row[col.key] ?? '—'}
                    </td>
                  ))}
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>
      {totalPages > 1 && (
        <div className="dt-footer">
          <button disabled={page <= 0} onClick={() => onPageChange && onPageChange(page - 1)}>Previous</button>
          <span>Page {page + 1} of {totalPages}</span>
          <button disabled={page >= totalPages - 1} onClick={() => onPageChange && onPageChange(page + 1)}>Next</button>
        </div>
      )}
    </div>
  );
};

export default DataTable;
