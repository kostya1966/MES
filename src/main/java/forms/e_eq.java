package forms;
import elements.*;
import prg.A;
import prg.P;
import prg.V;
    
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
     B[1] =P.addobjB(this, "B1", "Кнопка 2", "Описание работы кнопки 2"); 
     G[0] =P.addobjG(this,AL0,1,1,880, 500); 
     G[1] =P.addobjG(this,AL1,1,1,880, 500); 
     
     B[0].setVisible(false); // при создании кода программно 
     B[1].setVisible(false); // при создании кода программно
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
         String C[]={"Код оборудования","Название или модель оборудования","Код типа  оборудования","Статус код","Статус название","Время обновления статусов","Остаток выполнения операции сек.","Процент выполнения операции","Выполняемое кожзадание","Номер таска","Последнее кожзадание","Последний таск","Кол-во операций","Время получения нового статуса","Время формирования данных","Название типа оборудования","Инвентарный номер","Время последнего выполнения"};
         String F[]={"eq_id","eq_name","eq_type","state_id","state_name","time_update","end_time_sec","persentage","taskp","task_id","taskp_last","task_id_last","count_run","time_state","date_s","eq_ntype","inv_n","last_run"};
         int S[]={52,245,44,46,113,131,73,82,82,66,74,68,60,128,129,145,93,121};
     V.CAPTION=C;
     V.FIELD=F;    
     V.FSIZE=S;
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
            G[0].SCROLL.setBounds(1, 1, this.getWidth()/10*8, (this.getHeight()-80));
        }        
      if (G[1].SCROLL!=null) {
            G[1].SCROLL.setBounds(G[0].SCROLL.getX()+G[0].SCROLL.getWidth(), 1, this.getWidth()/10*2, (this.getHeight()-80));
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
         if ("B0".equals(name)) {//Для кнопки BO
           }
        if ("B32".equals(name)) {//Для кнопки B32 при вызове как справочник для выбора значений
            V.PARAMOT = new String[]{"OK"};
            THISFORM.DESTROY();
        }
        
    }
    
    
    
    
    
    
     }//окнчание класса
