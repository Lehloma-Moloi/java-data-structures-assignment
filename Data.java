/**
 * This class stores the term, statement and confidence score as an object.
 * it includes mutator and accessor methods
  */
public class Data
    {
        private String term;
        private String statement;
        private double score;

        /**
         * Constructs a new Data object with the specified term, statement, and score.
         *
         * @param term      the term associated with the statement
         * @param statement the statement about the term
         * @param score     the confidence score of the statement
         */
        public Data(String term,String statement,double score){
            this.term=term;
            this.statement=statement;
            this.score=score;
        }
        /**
         * Returns the term.
         *
         * @return the term
         */

        public String getTerm()
        {
            return this.term;
        }
        /**
         * Returns the statement.
         *
         * @return the statement
         */
        public String getStatement()
        {
            return this.statement;
        }
        /**
         * Returns the confidence score.
         *
         * @return the confidence score
         */
        public double getConfidence()
        {
            return this.score;
        }
        /**
         * Sets the term.
         *
         * @param term the term to set
         */
        public void setTerm(String term)
        {
            this.term=term;
        }
        /**
         * Sets the statement.
         *
         * @param statement the statement to set
         */
        public void setStatement(String statement)
        {
            this.statement=statement;
        }
        /**
         * Sets the confidence score.
         *
         * @param score the confidence score to set
         */
        public void setScore(double score)
        {
            this.score=score;
        }
    }
