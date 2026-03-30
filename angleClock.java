//1344
class Solution {
    public double angleClock(int hour, int minutes) {
        //double minute angel = minutes*6;
        //double hour angel = (hour% 12)* 30 + (minutes*0.5);
        double diff = Math.abs(30*hour + 0.5*minutes - 6*minutes);
        return Math.min(diff, 360 - diff); 
    }
}
