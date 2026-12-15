import java.util.ArrayList;
import java.util.List;

public class SachService {
    List<Sach> dss = new ArrayList<>();

    public void them(Sach s){
        dss.add(s);
    }
    public boolean sua(Sach s){
        if (s ==null){
            throw new IllegalArgumentException("Doi tuong khong duoc de trong");
        }
        if (s.getMaSach() == null || s.getMaSach().trim().isEmpty() ||
        s.getTenSach() == null || s.getTenSach().trim().isEmpty() ||
        s.getTacGia() == null || s.getTacGia().trim().isEmpty()){
            throw new IllegalArgumentException("Cac truong khong duoc de trong");
        }
        if (s.getNamXuatBan()<1990 || s.getNamXuatBan()>2025){
            throw new IllegalArgumentException("Nam xuat ban chi nam trong khoang tu 1990 den 2025 ");
        }
        for (Sach ds :dss ){
            if (ds.getMaSach() == null){
                ds.setTenSach(ds.getTenSach());
                ds.setTacGia(ds.getTacGia());
                ds.setNamXuatBan(ds.getNamXuatBan());
                ds.setGia(ds.getGia());
            }
        }
        return true;
    }



}
