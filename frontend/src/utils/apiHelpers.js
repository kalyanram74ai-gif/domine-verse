
export function extractError(err) {
  return err?.response?.data?.message || err?.message || 'An unexpected error occurred';
}

export function extractData(response) {
  if (response?.data?.success !== undefined) return response.data.data;
  return response?.data ?? response;
}

export function buildParams(obj = {}) {
  const params = {};
  for (const [k, v] of Object.entries(obj)) {
    if (v !== null && v !== undefined && v !== '') params[k] = v;
  }
  return params;
}

export function downloadBlob(blob, filename) {
  const url = window.URL.createObjectURL(blob);
  const a = document.createElement('a');
  a.href = url;
  a.download = filename;
  document.body.appendChild(a);
  a.click();
  a.remove();
  window.URL.revokeObjectURL(url);
}
