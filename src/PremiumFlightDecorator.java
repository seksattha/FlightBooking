public class PremiumFlightDecorator extends FlightDecorator{
    //ตามเคยพอมาเป็น class ปกติมันก็ต้องมี Constructor

    public PremiumFlightDecorator(Flight flight) {
        decoratedflight = flight;
    }

    //อันนี้เป็น abstract ที่บังคับให้ต้องใช้งานจาก class flight decorator


    @Override
    public String getDecoratedDescription() {
        return decoratedflight.getDescription() + "Premium Economy";
        //ตรงนี้ไปเอา getDescription ที่คลาสใน abstract ของ Flight มาใช้งาน แล้วก็เพิ่มของใหม่เอาไปว่า Economy
    }

    //ตรงนี้ก็ยังคงไปเอามาจาก class flight เพื่อที่จะทำการห่อหุ้มมันอีกที
    @Override
    double cost() {
        return decoratedflight.cost() + 2500;
        // เอา ฟังก์ชั่น cost ของเดิมมาใช้ แล้วก็แต่งราคาเพิ่มเข้าไป
    }
}
