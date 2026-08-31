import { FaSearch, FaTimes } from 'react-icons/fa';
import './SearchBar.css';

const SearchBar = ({ value, onChange, onSearch, placeholder = 'Search...', onClear }) => {
  const handleSubmit = (e) => {
    e.preventDefault();
    if (onSearch) onSearch(value);
  };
  return (
    <form className="search-bar" onSubmit={handleSubmit}>
      <FaSearch className="search-bar-icon" />
      <input
        type="text"
        value={value}
        onChange={(e) => onChange(e.target.value)}
        placeholder={placeholder}
      />
      {value && (
        <button type="button" className="search-bar-clear" onClick={() => { onChange(''); onClear && onClear(); }}>
          <FaTimes />
        </button>
      )}
      <button type="submit" className="search-bar-btn">Search</button>
    </form>
  );
};

export default SearchBar;
