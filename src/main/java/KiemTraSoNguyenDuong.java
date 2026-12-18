public class KiemTraSoNguyenDuong {
    public boolean KiemTraSoND(int n){
        if(n < 1 || n > 500){
            throw new IllegalArgumentException("So nguyen duong hop le 1 -> 500");
        }
        return true;
    }
}
