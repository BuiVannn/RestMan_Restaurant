package buivan.pttk.servlet;

import buivan.pttk.dao.ReceiptEntryDAO;
import buivan.pttk.dao.ReceiptEntryItemDAO;
import buivan.pttk.model.ReceiptEntry;
import buivan.pttk.model.ReceiptEntryItem;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.List;

@WebServlet("/invoice/entry")
public class InvoiceEntryServlet extends HttpServlet {
    private ReceiptEntryDAO receiptEntryDAO;
    private ReceiptEntryItemDAO itemDAO;

    @Override
    public void init() {
        receiptEntryDAO = new ReceiptEntryDAO();
        itemDAO = new ReceiptEntryItemDAO();
        System.out.println("✅ InvoiceEntryServlet initialized");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String receiptIdStr = request.getParameter("receiptId");

        if (receiptIdStr == null || receiptIdStr.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Thiếu receiptId");
            return;
        }

        try {
            int receiptId = Integer.parseInt(receiptIdStr.trim());

            // Lấy thông tin phiếu nhập (có Supplier và Staff)
            ReceiptEntry receiptEntry = receiptEntryDAO.getEntryDetailById(receiptId);

            if (receiptEntry == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Không tìm thấy phiếu nhập");
                return;
            }

            // Lấy danh sách items (có Ingredient)
            List<ReceiptEntryItem> items = itemDAO.getItemsByReceiptEntryId(receiptId);

            // Set attributes
            request.setAttribute("receiptEntry", receiptEntry);
            request.setAttribute("items", items);
            request.setAttribute("itemCount", items != null ? items.size() : 0);

            // Forward đến JSP
            RequestDispatcher dispatcher = request.getRequestDispatcher("/view/manager/ViewInvoiceEntry.jsp");
            dispatcher.forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "receiptId không hợp lệ");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Lỗi server");
        }
    }
}
