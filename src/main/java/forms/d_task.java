package forms;
import elements.*;
import prg.A;
import prg.FF;
import prg.P;
import prg.V;
    
public class d_task extends Formr {
 private final String AL1="d_task1";
 private final String AL2="d_task2";
 private  int WHERE_ID;
 public String FILEMEM="d_task.mem";
 String[] strm1 = {"Без обработки", "На валидации","Готовы к запуску","Переданы на предосмотр","Переданы на запуск"};
 String[] strm2 = {"date_valid_start is null", "not date_valid_start is null and date_valid_end is null"
                                             ,"not date_valid_end is null and  date_view is null "
                                             ,"not date_view is null and date_exp is null"
                                             ,"not date_exp is null"};
 
public d_task() {  
    super("d_task","Список плановых заданий  на запуск ",1000,500); 
        String[] REST=  P.RESTOREMEM(FILEMEM, 1);        
        if (FF.EMPTY(REST[0]) || !FF.NUM_ALL(REST[0])) {
         this.WHERE_ID = 0;
        } else {
         this.WHERE_ID=FF.VAL(REST[0]);   
        }
}
    
    @Override
    public void LOAD_OBJ() { //вызывается из конструктора
    //P.WRITE_INFO("Сообщение в инфопанели");        
        B[32] = P.addobjB(this, "B32", "Выбрать текущее значение", "Занести значение текущей записи в поле ввода"); //добавляем кнопку выбора текущей записи и закрытия формы
        B[32].setVisible(SPR); // если не справочник-выбора занчит не из поля ввода , значит невидимая
     B[0] =P.addobjB(this, "B0", "Выбрать группу  заданий", "Просмотр группы заданий по уровню обработки"); 
     B[1] =P.addobjB(this, "B1", "Кнопка 2", "Описание работы кнопки 2"); 
     F[0]=P.addobjF(this,"INFO", "", 200, 30); 
     F[0].SETREADONLY(true);
     G[0] =P.addobjG(this,AL1,1,1,880, 500); 
     G[1] =P.addobjG(this,AL2,1,1,880, 500); 
     //B[0].setVisible(false); // при создании кода программно 
     B[1].setVisible(false); // при создании кода программно
    }
    
   @Override
    public  void TABLEPROP(Gridr GRID) {//Свойства грида выполняется в P.addobjG
     GRID.VIEWRECNO=0; //не показывать номер записи в первой колонке -0
     GRID.RESTORECOL=1;//не восстанавливать размеры -0 
     GRID.ALIAS = GRID.getName();     //ИМЯ ГРИДА И АЛИАС СОВПАДАЮТ 
//   GRID.FREAD="d_task_K";//форма корректуры
     GRID.ENABLE_DEPLOY = false;  //вызов другой формы спецификации
     if (GRID.getName().equals(AL1)) {
       GRID.ENABLE_REFRESH=true;
     }
     
    }
   @Override
    public  void PREV_INITCOLUMN(Gridr GRID) {//Формирование массива для таблицы шапки и колонок , если несколько то по имени таблицы
   if (GRID.getName().equals(AL1)) {
         String C[]={"Номер запуска","Дата запуска","Заказ","Номер партии","Модель","Артикул","Размер","Количество","Вроемя получения","Начало валидации","Завершение валидации","На выбор к запуску","Вроемя отправки на запуск","Количество деталей","Номер тех.маршрута","Номер DataSet","Время последнего обращения препроцессора к заданию","Список деталей","Статус валидации","ПК получения","Загрузить ТМ (1)","Загрузить данные (1)"};
         String F[]={"task","dated","orders","part","model","art","asize","count","date_s","date_valid_start","date_valid_end","date_view","date_exp","countd","id_drive1","id_data","date_valid_update","list_details","status_valid","pc_s","ins_tm","ins_data"};
         int S[]={58,80,87,100,96,107,36,41,126,125,124,140,127,36,60,60,128,348,60,260,67,77};
     V.CAPTION=C;
     V.FIELD=F;    
     V.FSIZE=S;
   }
   if (GRID.getName().equals(AL2)) {
         String C[]={"Номер детали","Деталь обозначение","Полупара","Количество","Деталь название","Тип материала","Цвет материала"};
         String F[]={"detail_id","detail_code","npair","countd","detail_name","material_type","material_color"};
         int S[]={50,70,30,32,192,100,100};
     V.CAPTION=C;
     V.FIELD=F;    
     V.FSIZE=S;
    }
   
    }
    
   @Override
    public  String PREV_QUERY(Gridr GRID) {//Формирование строки запроса
   if (GRID.getName().equals(AL1)) {
    GETF("INFO").setText(strm1[WHERE_ID]);
    V.SELE="SELECT *  FROM d_task_v WHERE "+strm2[WHERE_ID]+" ORDER BY task DESC";
       // FF._CLIPTEXT(AL1);
   }
   if (GRID.getName().equals(AL2)) {
     String   list_details=A.GETVALS(AL1+".list_details");
    V.SELE="select a.*,get_pair(a.pair)  as npair,count as countd from d_task_d  a WHERE task=" +A.GETVALSQL(AL1+".task")+" ORDER BY detail_name,pair";
   }
  // P.P_SQL(title);
    return V.SELE;
  }
   
      @Override
     public void CHANGERECNO(Gridr GRID,int row,int rec)   {//выполняется при изменении записи в гриде
        if (GRID.getName().equals(AL1)) {
            QUERY(G[1]);
            if (G[0] != null) {
                G[0].SETFOCUS();
            }
        }
         
     }
    
   @Override
    public String PREV_QUERY_REC(Gridr GRID) {// для таблиц получение запроса для одиночной записи
        V.SELE = "SELECT *  FROM d_task_v WHERE task=" +A.GETVALSQL(AL1+".task");// для вызова при редактировании
        return V.SELE;
    }
    
    @Override
    public void LOC_ABOUT() {//Расположение объектов относительно друг друга
      if (G[0].SCROLL!=null) {
            G[0].SCROLL.setBounds(1, 1, this.getWidth()/10*8, (this.getHeight()-80));
        }        
      if (G[1].SCROLL!=null) {
            G[1].SCROLL.setBounds(G[0].SCROLL.getX()+G[0].SCROLL.getWidth(), 1, this.getWidth()/10*2, (this.getHeight()-80));
        }        
     locate(B[0],null,V.LOC_LEFT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(F[0],B[0],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[32],B[1],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
    }
    
  @Override    
  public void OPEN(){
  G[0].SETFOCUS();
  }
    
    @Override
    public boolean ISEDIT(Gridr GRID, int col) {//Разрешение на корректуру колонки
             if (GRID.FIELD[col-1].contains("BIT_")   ) {
                return false;
            }
        return super.ISEDIT(GRID, col); //по умолчанию запроещено false
    }
    
   @Override
    public void CLICK_ALL(String name) {//нажатие мышки на объекты формы
         if ("B0".equals(name)) {//тест
            //sequence_d_task   
            // delete from  d_task
            //delete from  s_drive1
            //delete from  d_data
/*             
            V.SELE=" insert into d_task (task,dated,orders,part,model,art,asize,count ) values ( nextval('sequence_d_task'),to_date('01.08.2020','dd.mm.yyyy'),cast(currval('sequence_d_task') as char(5)),'E'||cast(currval('sequence_d_task') as char(5))||'_45','First Model','First Article',45.0,10 )" ;
            if (P.SQLEXECUT(V.SELE)!=true){ return ;}
             QUERY(G[0]);
        */
            String[] strm1 = {"Без обработки", "На валидации","Готовы к запуску","Переданы на предосмотр","Переданы на запуск"};
            int BAR1 = P.MENU(strm1, B[4], new java.awt.Font("Arial", 1, 16));

            if (BAR1 == 0) {
                return;
            }
                WHERE_ID=BAR1-1;
                QUERY(G[0]);
           }
    }
    
    
    @Override
    public void DEPLOY(String name) { 
        String NAMEF="d_task"; 
        P.CLOSEFORM(NAMEF); 
        A.CLOSE(NAMEF); 
        Formr form=P.DOFORM(NAMEF); 
        form.PARENTFORM=this; 
    }    // для дочерних объектов на РАЗВЕРНУТЬ ИЗ ТУЛБАРА ДЛЯ ГРИДА 
    
    
    @Override
    public void DESTROY() {
        P.SAVETOMEM(FILEMEM,new String[]{FF.STR(WHERE_ID)});
        super.DESTROY(); //
    }
    
    
     }//окнчание класса
