import { utils, writeFile } from 'xlsx'
import jsPDF from 'jspdf'
import autoTable from 'jspdf-autotable'

export const exportToXlsx = (rows, filename) => {
  const worksheet = utils.json_to_sheet(rows)
  const workbook = utils.book_new()
  utils.book_append_sheet(workbook, worksheet, 'Data')
  writeFile(workbook, `${filename}.xlsx`)
}

export const exportToPdf = (columns, rows, filename) => {
  const doc = new jsPDF({ orientation: 'landscape' })
  autoTable(doc, {
    head: [columns.map((column) => column.label)],
    body: rows.map((row) => columns.map((column) => column.accessor(row))),
  })
  doc.save(`${filename}.pdf`)
}
