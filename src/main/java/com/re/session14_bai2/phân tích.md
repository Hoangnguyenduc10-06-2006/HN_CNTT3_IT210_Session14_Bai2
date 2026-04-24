Nếu không có Transaction, mỗi câu lệnh sẽ tự commit riêng. Luồng xảy ra như sau: cập nhật trạng thái đơn hàng sang "CANCELLED" → commit ngay → sau đó thực hiện bước “Hoàn kho” nhưng bị lỗi (order.getProductId() = null) nên không chạy được. Vì không có transaction chung nên không có rollback, trạng thái đơn đã đổi vẫn giữ nguyên.
Thiệt hại:


Kho không được hoàn lại số lượng → tồn kho bị thiếu (mất hàng ảo).


Dữ liệu không nhất quán giữa đơn hàng và kho.


Có thể dẫn đến sai lệch báo cáo và overselling.

