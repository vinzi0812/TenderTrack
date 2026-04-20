import { useEffect, useState } from 'react';
import { TenderItem } from '../types/index';
import { tenderItemAPI } from '../services/api';

export default function TenderItemList() {
  const [items, setItems] = useState<TenderItem[]>([]);
  const [category, setCategory] = useState<string>('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    if (category) {
      fetchItemsByCategory(category);
    }
  }, [category]);

  const fetchItemsByCategory = async (cat: string) => {
    try {
      setLoading(true);
      const response = await tenderItemAPI.findByCategoryOrderedByRate(cat);
      setItems(response.data);
      setError(null);
    } catch (err) {
      setError('Failed to fetch items');
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  if (loading && category) {
    return <div className="container">Loading items...</div>;
  }

  if (error) {
    return <div className="container error">{error}</div>;
  }

  return (
    <div className="container">
      <h2>Tender Items - Rate Comparison</h2>
      <div className="search-box">
        <input
          type="text"
          placeholder="Enter category to search..."
          value={category}
          onChange={(e) => setCategory(e.target.value)}
        />
      </div>

      {category && items.length === 0 ? (
        <p>No items found for category: {category}</p>
      ) : category ? (
        <table className="table">
          <thead>
            <tr>
              <th>Item Code</th>
              <th>Item Name</th>
              <th>Unit</th>
              <th>Quantity</th>
              <th>Rate</th>
              <th>Total Amount</th>
            </tr>
          </thead>
          <tbody>
            {items.map((item) => (
              <tr key={item.id}>
                <td>{item.itemCode}</td>
                <td>{item.itemName}</td>
                <td>{item.unit}</td>
                <td>{item.quantity}</td>
                <td>₹{item.rate.toFixed(2)}</td>
                <td>₹{item.totalAmount.toFixed(2)}</td>
              </tr>
            ))}
          </tbody>
        </table>
      ) : (
        <p>Select a category to view items</p>
      )}
    </div>
  );
}

