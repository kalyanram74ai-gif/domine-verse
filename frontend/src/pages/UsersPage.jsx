import { useEffect, useState } from 'react';
import { FaSearch, FaUserPlus } from 'react-icons/fa';
import { userService } from '../services/userService';
import './UsersPage.css';

const UsersPage = () => {
  const [users, setUsers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [search, setSearch] = useState('');
  const [page, setPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);
  const [totalElements, setTotalElements] = useState(0);

  const fetchUsers = async () => {
    setLoading(true);
    try {
      const res = await userService.getUsers({
        search: search || undefined,
        page,
        size: 10,
        sortBy: 'id',
        sortDir: 'desc',
      });
      if (res.success && res.data) {
        setUsers(res.data.content || []);
        setTotalPages(res.data.totalPages || 0);
        setTotalElements(res.data.totalElements || 0);
      }
    } catch (err) {
      console.error('Failed to load users', err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchUsers();
  }, [page]);

  const handleSearch = (e) => {
    e.preventDefault();
    setPage(0);
    fetchUsers();
  };

  return (
    <div className="users-page">
      <div className="page-header">
        <div>
          <h1>User Management</h1>
          <p>Manage platform users, roles and access</p>
        </div>
      </div>

      <div className="toolbar">
        <form onSubmit={handleSearch} className="search-form">
          <div className="search-input-wrapper">
            <FaSearch className="search-icon" />
            <input
              type="text"
              placeholder="Search users..."
              value={search}
              onChange={(e) => setSearch(e.target.value)}
            />
          </div>
          <button type="submit" className="btn-secondary">Search</button>
        </form>
      </div>

      <div className="table-card">
        {loading ? (
          <div className="table-loading">
            <div className="spinner" />
            <p>Loading users...</p>
          </div>
        ) : (
          <>
            <div className="table-wrapper">
              <table className="data-table">
                <thead>
                  <tr>
                    <th>ID</th>
                    <th>Username</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Roles</th>
                    <th>Status</th>
                    <th>Active</th>
                  </tr>
                </thead>
                <tbody>
                  {users.length === 0 ? (
                    <tr>
                      <td colSpan={7} className="empty-cell">No users found</td>
                    </tr>
                  ) : (
                    users.map((u) => (
                      <tr key={u.id}>
                        <td>{u.id}</td>
                        <td className="font-medium">{u.username}</td>
                        <td>{u.fullName || '—'}</td>
                        <td>{u.email}</td>
                        <td>
                          <div className="role-tags">
                            {(u.roles || []).map((r) => (
                              <span key={r} className="role-tag">{r}</span>
                            ))}
                          </div>
                        </td>
                        <td>
                          <span className={`status-badge status-${(u.status || '').toLowerCase()}`}>
                            {u.status}
                          </span>
                        </td>
                        <td>
                          <span className={`active-dot ${u.isActive ? 'active' : 'inactive'}`} />
                          {u.isActive ? 'Yes' : 'No'}
                        </td>
                      </tr>
                    ))
                  )}
                </tbody>
              </table>
            </div>
            <div className="table-footer">
              <span className="table-info">
                Showing {users.length} of {totalElements} users
              </span>
              <div className="pagination">
                <button
                  disabled={page === 0}
                  onClick={() => setPage((p) => p - 1)}
                  className="btn-page"
                >
                  Previous
                </button>
                <span className="page-indicator">
                  Page {page + 1} of {Math.max(totalPages, 1)}
                </span>
                <button
                  disabled={page >= totalPages - 1}
                  onClick={() => setPage((p) => p + 1)}
                  className="btn-page"
                >
                  Next
                </button>
              </div>
            </div>
          </>
        )}
      </div>
    </div>
  );
};

export default UsersPage;
