public class Data
{
    public class Data
    {
        private String term;
        private String statement;
        private double score;

        public Data(String term,String statement,double score){
            this.term=term;
            this.statement=statement;
            this.score=score;
        }
        //return term
        public String getTerm()
        {
            return this.term;
        }
        //return statement
        public String getStatement()
        {
            return this.statement;
        }
        //return confidence score
        public double getConfidence()
        {
            return this.score;
        }
        // set the term
        public void setTerm(String term)
        {
            this.term=term;
        }
        //set the statement
        public void setStatement(String statement)
        {
            this.statement=statement;
        }
        //set the confidence score
        public void setScore(double score)
        {
            this.score=score;
        }
    }

}
