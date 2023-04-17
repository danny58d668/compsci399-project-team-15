import sqlite3
from sqlite3 import Error
import os, sys
import pandas as pd

class sqliteCreation():
    def __init__(self):
        self.orgList = []
        self.database = os.path.join(sys.path[0], "StudyPalDB.db")

    def create_connection(self, db_file):
        conn = None
        try:
            self.connect = sqlite3.connect(db_file)
            return self.connect
        except Error as e:
            print(e)

    def create_tables(self):
        sql_create_courses_table = """ CREATE TABLE IF NOT EXISTS courses (
                                            course_id text PRIMARY KEY,
                                            course_name text NOT NULL
                                        ); """
                                        
        conn = self.create_connection(self.database)
        if conn is not None:
            self.create_table(conn, sql_create_courses_table)
            print("create_tables: DONE")
        else:
            print("Error! cannot create the database connection.")

    def create_table(self, conn, create_table_sql):
        try:
            c = conn.cursor()
            c.execute(create_table_sql)
        except Error as e:
            print(e)

    def add_data(self):
        conn = self.create_connection(self.database)
        cur = conn.cursor()
        
        path = os.path.abspath('Course_id_full.xlsx')
        data = pd.read_excel(path)
        courses = data['Course ID'].tolist()
        names = data['Name'].tolist()
        print(len(courses))
        for i in range(len(courses)):
            if "'" in names[i] and "''" not in names[i]:
                names[i] = names[i][:names[i].rfind("'")] + "'" + names[i][names[i].rfind("'"):]
            query = f"INSERT INTO courses (course_id, course_name) VALUES ('{courses[i]}', '{names[i]}')"
            self.add_to_table(cur, query)
        print("add_data: done")
        conn.commit()
        
    def add_to_table(self, cur, query):
        try:
            cur.execute(query)
        except Exception as e:
            print(e)
            print(query)

if __name__ == '__main__':
    sql = sqliteCreation()
    sql.create_tables()
    sql.add_data()
    
    


