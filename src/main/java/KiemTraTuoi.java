public class KiemTraTuoi {
    //Kiem tra tuoi
    //tuoi =>50 thi nghi huu
    // 18<= tuoi <50 thi di lam
    // tuoi < 18 thi di hoc
    public String KiemTraTrangThai(int tuoi){
        if(tuoi < 0 || tuoi > 110) {
            throw new IllegalArgumentException("Tuoi khong hop le");
        }

        if(tuoi >= 50) {
            return "Nghi huu";
        }else if(tuoi >= 18){
            return "Di lam";
        }else{
            return "Di hoc";
        }
    }
}
