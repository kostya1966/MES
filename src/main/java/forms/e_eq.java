package forms;
import elements.*;
import prg.A;
import prg.P;
import prg.V;

import java.awt.*;

public class e_eq extends Formr {
 private final String AL0="e_eq";
 private final String AL1="e_eq_op";
 
public e_eq() {  
    super("e_eq","Статус оборудования",1000,300); 
}
    
    @Override
    public void LOAD_OBJ() { //вызывается из конструктора
    //P.WRITE_INFO("Сообщение в инфопанели");        
        B[32] = P.addobjB(this, "B32", "Выбрать текущее значение", "Занести значение текущей записи в поле ввода"); //добавляем кнопку выбора текущей записи и закрытия формы
        B[32].setVisible(SPR); // если не справочник-выбора занчит не из поля ввода , значит невидимая
     B[0] =P.addobjB(this, "B0", "Кнопка 1", "Описание работы кнопки 1");
     B[1] =P.addobjB(this, "B1", "Сервисные функции", "Дополнительные функции управления оборудованием");
        G[0] =P.addobjG(this,AL0,1,1,880, 500);
     G[1] =P.addobjG(this,AL1,1,1,880, 500); 
     
     B[0].setVisible(false); // при создании кода программно 
    // B[1].setVisible(false); // при создании кода программно
    }
    
   @Override
    public  void TABLEPROP(Gridr GRID) {//Свойства грида выполняется в P.addobjG
     GRID.VIEWRECNO=0; //не показывать номер записи в первой колонке -0
     GRID.RESTORECOL=1;//не восстанавливать размеры -0 
     GRID.ALIAS = GRID.getName();     //ИМЯ ГРИДА И АЛИАС СОВПАДАЮТ 
     GRID.QUERY_MESS=false; //не показывать сообщение запроса данных
     if (GRID.getName().equals(AL0)) {
        GRID.ENABLE_REFRESH=true; //разрешено включить автообновление
        GRID.HEADERH=80;
     }
     GRID.ENABLE_DEPLOY = false;  //вызов другой формы спецификации
    }
    
   @Override
    public  void PREV_INITCOLUMN(Gridr GRID) {//Формирование массива для таблицы шапки и колонок , если несколько то по имени таблицы
   if (GRID.getName().equals(AL0)) {
       V.CAPTION= new String[]{"Код оборудования","Адресация роботов","Название или модель оборудования","Код типа  оборудования","Статус название","Выполняемое кожзадание","Номер таска","Код операции","Название операции","Время запроса операции","Остаток выполнения операции сек.","Процент выполнения операции","Статус ошшибки","Кол-во операций","Последнее кожзадание","Последний таск","Время обновления статусов","Время получения нового статуса","Время формирования данных","Время последнего выполнения","Название типа оборудования","Инвентарный номер","Статус код"};
       V.FIELD= new String[]{"eq_id","map","eq_name","eq_type","state_name","taskp","task_id","code_op","name_op","time_op","end_time_sec","persentage","error","count_run","taskp_last","task_id_last","time_update","time_state","date_s","last_run","eq_ntype","inv_n","state_id"};
       V.FSIZE= new int[]{52,60,210,44,80,59,51,48,172,125,65,68,52,52,74,68,131,128,129,121,145,93,46};
   }
   if (GRID.getName().equals(AL1)) {
         String C[]={"Код операции","Название операции","Код оборудования"};
         String F[]={"code_op","name_op","eq_id"};
         int S[]={65,312,68};
     V.CAPTION=C;
     V.FIELD=F;    
     V.FSIZE=S;
   }
   
    }
    
   @Override
    public  String PREV_QUERY(Gridr GRID) {//Формирование строки запроса
           if (GRID.getName().equals(AL0)) {
             V.SELE="SELECT *  FROM e_eq ORDER BY eq_id";
           }
           if (GRID.getName().equals(AL1)) {
             V.SELE="SELECT *  FROM e_eq_op WHERE eq_id=" +A.GETVALSQL(AL0+".eq_id")+" ORDER BY code_op";
           }
           
    return V.SELE;
  }
    
   @Override
    public String PREV_QUERY_REC(Gridr GRID) {// для таблиц получение запроса для одиночной записи
        V.SELE = "SELECT *  FROM st_eq_v WHERE eq_id=" +A.GETVALSQL(AL1+".eq_id");// для вызова при редактировании
        return V.SELE;
    }
    
    @Override
    public void LOC_ABOUT() {//Расположение объектов относительно друг друга
      if (G[0].SCROLL!=null) {
            G[0].SCROLL.setBounds(1, 1, this.getWidth()/10*10, (this.getHeight()-80));
        }        
      if (G[1].SCROLL!=null) {
            G[1].SCROLL.setBounds(G[0].SCROLL.getX()+G[0].SCROLL.getWidth(), 1, this.getWidth()/10*0, (this.getHeight()-80));
        }        
      
     locate(B[0],null,V.LOC_LEFT,0,G[1].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[1],B[0],V.LOC_RIGHT,0,G[1].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[32],B[1],V.LOC_RIGHT,0,G[1].SCROLL,V.LOC_DOWN,0) ;  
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
        if (GRID.getName().equals(AL0)) {
            QUERY(G[1]);
            if (G[0] != null) {
                //G[0].SETFOCUS();
            }
        }
         
     }
    
   @Override
    public void CLICK_ALL(String name) {//нажатие мышки на объекты формы
         if ("B1".equals(name)) {//Для кнопки B1 сервисные функции
             if ("B1".equals(name)) {//
                 String eq_id=A.GETVALS(AL0+".eq_id");
                 String eq_type=A.GETVALS(AL0+".eq_type");
                 int opm=  P.MENU(new String[]{"Изменить статус ошибки","Обнулить задание"
                         ,"Обнулить счетчик операций для "+eq_id,"Обнулить счетчик операций для группы "+eq_type}, B[1], new java.awt.Font("Arial", 1, 16));
                 if (opm==0) {
                     return ;
                 }
                 String url=A.GETVALS("CONFIG.http_host")+":"+A.GETVALS("CONFIG.port_http")+"/BACK?" ;
                 String in="code=E"+opm+"&eq_id="+eq_id;
                 String out=P.WEB_GET(url+in,"",""); //http://172.31.1.90:8001/BACK?code=E01&eq_id=4
                 P.MESS(out); ;
                 //QUERY_REC(G[0]);
                 QUERY(G[0]);
                 G[0].SETFOCUS();

             }
           }
        if ("B32".equals(name)) {//Для кнопки B32 при вызове как справочник для выбора значений
            V.PARAMOT = new String[]{"OK"};
            THISFORM.DESTROY();
        }
        
    }

    //изменение цвета в зависимости от условия
    @Override
    public Color DYNAMIC_CELL(Gridr grid, Component cell, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        String name=grid.FIELD[column - 1];
        if ((grid.getName().equals(AL0)  && ( name.equals("taskp")
                || name.equals("error")
        )) ){ //
            int taskp = A.GETVALN( AL0 + ".taskp", row + 1);
            int error = A.GETVALN( AL0 + ".error", row + 1);

            Color color = new Color(255, 255, 255);
            if ((name.equals("taskp") && taskp>0)
            ) {
                color = new Color(0, 255, 0); //
            }
            if ((name.equals("taskp") && error>0)){
            color = new Color(255, 0, 0);
            }

              //  color = new Color(255, 255, 0); // желтый
            return color;
        }
        return null;
    }

    
    
    
    
     }//окнчание класса
