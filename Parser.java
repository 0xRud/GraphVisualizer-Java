public class Parser {
    String text;
    public Parser(){
        setExpression("");
    }
    
    public Expression expressionBuilder(){
       Expression e = newExpressionBuilder(getExpression()).variables("x").build();

    }
    public String getExpression() {
        return text;
    }
    public void setExpression(String expression) {
        this.text = expression;
    }
    // basically the text is passed to the parser through the paneltext 
    // then drawn by another functionin the panel
    // throw an exception if the expression is invalid
}
