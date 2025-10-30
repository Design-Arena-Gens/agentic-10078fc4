import { useCallback, useEffect, useMemo, useState } from 'react'

const useCrud = (service, { autoFetch = true } = {}) => {
  const [items, setItems] = useState([])
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState(null)

  const fetchItems = useCallback(async () => {
    setLoading(true)
    setError(null)
    try {
      const data = await service.list()
      setItems(data)
    } catch (err) {
      console.error(err)
      setError(err)
    } finally {
      setLoading(false)
    }
  }, [service])

  useEffect(() => {
    if (autoFetch) {
      fetchItems()
    }
  }, [autoFetch, fetchItems])

  const createItem = useCallback(async (payload) => {
    const created = await service.create(payload)
    setItems((prev) => [created, ...prev])
    return created
  }, [service])

  const updateItem = useCallback(async (id, payload) => {
    const updated = await service.update(id, payload)
    setItems((prev) => prev.map((item) => (item.id === id ? updated : item)))
    return updated
  }, [service])

  const deleteItem = useCallback(async (id) => {
    await service.remove(id)
    setItems((prev) => prev.filter((item) => item.id !== id))
  }, [service])

  return useMemo(() => ({
    items,
    loading,
    error,
    fetchItems,
    createItem,
    updateItem,
    deleteItem,
    setItems,
  }), [items, loading, error, fetchItems, createItem, updateItem, deleteItem])
}

export default useCrud
