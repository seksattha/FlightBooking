public abstract class FlightDecorator extends Flight {
    Flight decoratedflight;
    // เอา Class นี้มาทำการห่อหุ้มตรงนี้
    //ส่วนพวกราคาที่จะทำการปรับแต่งจะไปอยู่ใน concrete class ของคลาสนี้ โดยใช้ความสามารถของ
    // class Flight เหมือนเดิม (เอาง่าย ๆ โดนห่อหุ้มโดย decorator concrete class นั้นเอง)


    public abstract String getDescription();



}
