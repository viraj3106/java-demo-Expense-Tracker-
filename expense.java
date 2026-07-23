public class expense {
    private String desc;
    private double amt;
    private String date;
    private String cat;

    public expense(String desc, double amt, String date, String cat) {
        this.desc = desc;
        this.amt = amt;
        this.date = date;
        this.cat = cat;
    }

    public String getDesc() {
        return desc;
    }

    public double getAmt() {
        return amt;
    }

    public String getDate() {
        return date;
    }

    public String getCat() {
        return cat;
    }

    public String toString() {
        return desc + " - " + cat + " - " + date + " - $" + amt;
    }
}
</｜｜DSML｜｜parameter>
</invoke>
</｜｜DSML｜｜tool_calls>
