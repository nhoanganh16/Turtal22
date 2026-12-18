import java.util.ArrayList;
import java.util.List;

public class SachService {
    private List<Sach> listSach = new ArrayList<>();

    private void validate(Sach sach){
        if(sach == null){
            throw new IllegalArgumentException("Khong duoc bo trong sach");
        }
        if(sach.getMaSach() == null || sach.getMaSach().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc bo trong ten sach");
        }
        if(sach.getTenSach() == null || sach.getTenSach().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc bo trong ten sach");
        }
        if(sach.getTacGia() == null || sach.getTacGia().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc bo trong tac gia sach");
        }
        if(sach.getNamXuatBan() < 1990 || sach.getNamXuatBan() > 2025){
            throw new IllegalArgumentException("NXB sach hop le 1900 -> 2025");
        }
        if(sach.getGia() <= 0){
            throw new IllegalArgumentException("Gia sach hop le >  0");
        }
    }
    public boolean addSach(Sach sach){
        validate(sach);
        listSach.add(sach);
        return true;
    }

    public boolean updateSach(Sach sach){
        validate(sach);
        for(Sach s : listSach){
            if(s.getMaSach().equals(sach.getMaSach())){
                s.setTenSach(sach.getTenSach());
                s.setNamXuatBan(sach.getNamXuatBan());
                s.setGia(sach.getGia());
                s.setTacGia(sach.getTacGia());
                return true;
            }
        }
        throw new IllegalArgumentException("Khong tim thay ma sach de sua");
    }
}
