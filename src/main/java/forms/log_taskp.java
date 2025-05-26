package forms;
import elements.*;
import prg.A;
import prg.FF;
import prg.P;
import prg.V;
    
public class log_taskp extends Formr {
 private final String AL1="log_taskp";
 public String FILEMEM="log_taskp.mem";
 public String taskp_filtr=V.PARAMTO[0]==null?"":V.PARAMTO[0];


public log_taskp() {  
    super("log_taskp","Протокол обмена на выполнение тех. операций ",500,300);
}
    
    @Override
    public void LOAD_OBJ() { //вызывается из конструктора
    //P.WRITE_INFO("Сообщение в инфопанели");        
     B[0] =P.addobjB(this, "B0", "Удалить LOG", "Удаляет из таблицы все записи логирования"); 
     B[1] =P.addobjB(this, "B1", "Выбрать задание", "Установить/сбросить фильтр на определенное кожзадание ");
     B[2] =P.addobjB(this, "B2", "Перезапустить операцию", "Перезапустить текущую операцию для текущего  задания"); 
     B[3] =P.addobjB(this, "B3", "Завершить операцию", "Программно завершить текущую операцию для текущего  задания"); 
     B[4] =P.addobjB(this, "B4", "Исключить  задание", "Программно завершить выполнение текущего задания (статус ошибка 13)"); 
     B[0].setEnabled(P.VALID_MENUD("102") || V.USER_ADMIN>=3); // доступ 
     //B[1].setVisible(false); // при создании кода программно
     B[2].setVisible(false); // при создании кода программно
     B[3].setVisible(false); // при создании кода программно
     B[4].setVisible(false); // при создании кода программно
     
     CH[0] = P.addobjCH(this, "CH0", "Без расчетов");     //
     G[0] =P.addobjG(this,AL1,1,1,880, 500); 
    }
    
   @Override
    public  void TABLEPROP(Gridr GRID) {//Свойства грида выполняется в P.addobjG
     GRID.VIEWRECNO=0; //не показывать номер записи в первой колонке -0
     GRID.RESTORECOL=1;//не восстанавливать размеры -0 
     GRID.ALIAS = GRID.getName();     //ИМЯ ГРИДА И АЛИАС СОВПАДАЮТ 
//   GRID.FREAD="log_taskp_K";//форма корректуры
     GRID.ENABLE_DEPLOY = false;  //вызов другой формы спецификации
     GRID.ENABLE_REFRESH=true; //разрешено включить автообновление
     GRID.QUERY_MESS=false;
     
    }
   @Override
    public  void PREV_INITCOLUMN(Gridr GRID) {//Формирование массива для таблицы шапки и колонок , если несколько то по имени таблицы
       V.CAPTION= new String[]{"Ид. записи","Номер кожзадания","Код ТО","Название тех. операции","Отправитель","Получатель - исполнитель","Статус выполнения","Описание действия","Время  действия","Номер таска","Сообщение json","Номер конф."};
       V.FIELD= new String[]{"id","taskp","code_op","name_op","eq_source","eq_target","status_run","text","time_run","task_id","json","idconfig"};
       V.FSIZE= new int[]{76,65,59,283,58,53,45,329,131,58,1432,50};
    }
    
   @Override
    public  String PREV_QUERY(Gridr GRID) {//Формирование строки запроса
        String SELE="";
        String WHERE="";
       if (!taskp_filtr.isEmpty()) { //если ФИЛЬРТ ПО  ЗАДАНИЮ
           WHERE = WHERE + " AND taskp="+taskp_filtr;
       }
    if (CH[0].GETVALUE()) { //если включили без сообщений промежуточных
        WHERE = WHERE + " AND vid>2";
    }
    if (!WHERE.isEmpty()) {
        WHERE=" WHERE "+FF.SUBSTR(WHERE,5);
    }
     SELE="SELECT *  FROM log_taskp "+WHERE+" ORDER BY id DESC LIMIT 9000";
     setTitle("Протокол обмена на выполнение тех.операций "+(taskp_filtr.equals("")?" ПО ВСЕМ ЗАДАНИЯМ":"по ЗАДАНИЮ:"+taskp_filtr));
     return SELE;
  }
    
   @Override
    public String PREV_QUERY_REC(Gridr GRID) {// для таблиц получение запроса для одиночной записи
        V.SELE = "SELECT *  FROM log_taskp WHERE ПОЛЕ-КЛЮЧ" +A.GETVALSQL(AL1+".ПОЛЕ-КЛЮЧ");// для вызова при редактировании
        return V.SELE;
    }
    
    @Override
    public void LOC_ABOUT() {//Расположение объектов относительно друг друга
      if (G[0].SCROLL!=null) {
            G[0].SCROLL.setBounds(1, 1, this.getWidth()-20, this.getHeight()-80);
        }        
     locate(B[0],null,V.LOC_LEFT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[1],B[0],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[2],B[1],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[3],B[2],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[4],B[3],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(CH[0],B[4],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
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
     public void CHANGERECNO(Gridr GRID,int row,int rec)   {//выполняется при изменении записи в гриде
     }
    
   @Override
    public void CLICK_ALL(String name) {//нажатие мышки на объекты формы
         if ("B0".equals(name)) {//Для кнопки BO
          if (P.MESSYESNO("Удалить все записи логирования ?")!=0) {
              return ;
          }
            V.SELE = "" ;
            V.SELE=V.SELE+"DELETE FROM log_taskp  ;"+"\n";
            if (P.SQLEXECUT(V.SELE)!=true){ return ;}
            QUERY(G[0]);             
            G[0].SETFOCUS();            
           }
         if ("B1".equals(name)) {//ыильтр на задание
             V.SELE = "" ;
             V.SELE=V.SELE+"SELECT taskp FROM log_taskp GROUP BY taskp LIMIT 20 ORDER BY taskp DESC LIMIT 20 ;"+"\n";
             //if (P.SQLEXECT(V.SELE,"UD")==null) { return ;}
             String[] strm1=P.FILL_ARRAY_FROM_QUERY(V.SELE);
             strm1[0]="ВСЕ ЗАДАНИЯ";
             int BAR1 = P.MENU(strm1, B[1], new java.awt.Font("Arial", 1, 16));

             if (BAR1 == 0) {
                 return;
             }
             if (BAR1 == 1) {
                 taskp_filtr="";
             } else {
                 taskp_filtr=strm1[BAR1-1];
             }
            // setTitle("Протокол обмена на выполнение тех.операций "+strm1[BAR1-1]);
             QUERY(G[0]);
             G[0].SETFOCUS();
         }
         if ("B2".equals(name)) {//
          String taskp=  A.GETVALS(AL1+".taskp"); 
          String code_op=  A.GETVALS(AL1+".code_op"); 
          if (P.MESSYESNO("Перезапустить операцию "+code_op+" по заданию "+taskp+" ?")!=0) {
              return ;
          }
            V.SELE = "" ;
            V.SELE=V.SELE+"UPDATE d_taskp4 SET status_run=0 WHERE taskp="+taskp+" AND code_op="+code_op+ ";\n";
            V.SELE=V.SELE+"UPDATE d_taskp1 SET status_run=0 WHERE taskp="+taskp+ ";\n";
            if (P.SQLEXECUT(V.SELE)!=true){ return ;}
            G[0].SETFOCUS();            
           }
         if ("B3".equals(name)) {//
          String taskp=  A.GETVALS(AL1+".taskp"); 
          String code_op=  A.GETVALS(AL1+".code_op"); 
          if (P.MESSYESNO("Закрыть как выполненную операцию "+code_op+" по заданию "+taskp+" ?")!=0) {
              return ;
          }
            V.SELE = "" ;
            V.SELE=V.SELE+"UPDATE d_taskp4 SET status_run=5 WHERE taskp="+taskp+" AND code_op="+code_op+ ";\n";
            V.SELE=V.SELE+"UPDATE d_taskp1 SET status_run=0 WHERE taskp="+taskp+ ";\n";
            if (P.SQLEXECUT(V.SELE)!=true){ return ;}
            G[0].SETFOCUS();            
           }
         if ("B4".equals(name)) {//
          String taskp=  A.GETVALS(AL1+".taskp"); 
          String code_op=  A.GETVALS(AL1+".code_op"); 
          if (P.MESSYESNO("Исключить из обработки  задание "+taskp+" ? (поставить в ошибку 13))")!=0) {
              return ;
          }
            V.SELE = "" ;
            V.SELE=V.SELE+"UPDATE d_taskp1 SET status_run=13 WHERE taskp="+taskp+ ";\n";
            if (P.SQLEXECUT(V.SELE)!=true){ return ;}
            G[0].SETFOCUS();            
           }
         
        if ("CH0".equals(name)) {//Включить 
            QUERY(G[0]);             
            G[0].SETFOCUS();            
        }
        
    }
    
    
    @Override
    public void DEPLOY(String name) { 
        String NAMEF="log_taskp"; 
        P.CLOSEFORM(NAMEF); 
        A.CLOSE(NAMEF); 
        Formr form=P.DOFORM(NAMEF); 
        form.PARENTFORM=this; 
    }    // для дочерних объектов на РАЗВЕРНУТЬ ИЗ ТУЛБАРА ДЛЯ ГРИДА 
    
    
    
    
     }//окнчание класса
