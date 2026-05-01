public class Newspaper {
    String article;
    //Paid or not paid 0 or 1
    int target;

    public Newspaper() {
        this.article = "";
        this.target = 0;
    }

    public Newspaper(String article, int target) {
        this.article = article;
        this.target = target;
    }

    public void setArticle(String article) {
        this.article = article;
    }

    public String getArticle() {
        return article;
    }

    public void setTarget(int target) {
        this.target = target;
    }

    public int getTarget() {
        return target;
    }
}
