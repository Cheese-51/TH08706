public class KiemTraSoNguyen {
    public boolean kiemTraSoNguyen(int i){
        if (i<1||i>100){
            throw new IllegalArgumentException("So phai nam trong khoang tu 1 den 100");
        }
        return true;
    }
}
