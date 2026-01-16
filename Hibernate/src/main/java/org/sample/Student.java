package org.sample;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {
		
	    @Id
		private int rollno;
		private String sName;
		private int sMarks;
		
		public int getrollno()
		{
			return rollno;
		}
		
		public void setrollno(int rollno)
		{
			this.rollno=rollno;
		}
		public String getsName()
		{
			return sName;
		}
		
		public void setsName(String sName)
		{
			this.sName=sName;
		}
		public int getsMarks()
		{
			return sMarks;
		}
		
		public void setsMarks(int sMarks)
		{
			this.sMarks=sMarks;
		}
		
		@Override
		public String toString()
		{
			return "Student{"+"Roll no: " + rollno +" Name: "+sName+" Marks: "+sMarks+"}";
		}

}
