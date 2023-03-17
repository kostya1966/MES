package forms;
import elements.*;
import prg.A;
import prg.P;
import prg.V;
    
public class log_task_id extends Formr {
 private final String AL1="log_task_id";
public log_task_id() {  
    super("log_task_id","Лог статуса задания для оборудования (контроллер) ",300,300); 
}
    
    @Override
    public void LOAD_OBJ() { //вызывается из конструктора
    //P.WRITE_INFO("Сообщение в инфопанели");        
        B[32] = P.addobjB(this, "B32", "Выбрать текущее значение", "Занести значение текущей записи в поле ввода"); //добавляем кнопку выбора текущей записи и закрытия формы
        B[32].setVisible(SPR); // если не справочник-выбора занчит не из поля ввода , значит невидимая
     B[0] =P.addobjB(this, "B0", "Удалить LOG", "Удаляет из таблицы все записи логирования"); 
     B[1] =P.addobjB(this, "B1", "Кнопка 2", "Описание работы кнопки 2"); 
     G[0] =P.addobjG(this,AL1,1,1,880, 500); 
     B[0].setEnabled(P.VALID_MENUD("102") || V.USER_ADMIN>=3); // доступ 
     B[1].setVisible(false); // при создании кода программно
    }
    
   @Override
    public  void TABLEPROP(Gridr GRID) {//Свойства грида выполняется в P.addobjG
     GRID.VIEWRECNO=0; //не показывать номер записи в первой колонке -0
     GRID.RESTORECOL=1;//не восстанавливать размеры -0 
     GRID.ALIAS = GRID.getName();     //ИМЯ ГРИДА И АЛИАС СОВПАДАЮТ 
     GRID.ENABLE_DEPLOY = false;  //вызов другой формы спецификации
     GRID.ENABLE_REFRESH=true; //разрешено включить автообновление
     GRID.QUERY_MESS=false;
     
    }
   @Override
    public  void PREV_INITCOLUMN(Gridr GRID) {//Формирование массива для таблицы шапки и колонок , если несколько то по имени таблицы
         String C[]={"Ид. записи","Ид. кожзадания","Ид. пакета обмена","Ид. оборудования","Статус","Время получения","Доп. операция","Тип тех. операции","Код ТО","Название ТО","Отправитель","Получатель","JSON","Номер конф."};
         String F[]={"id","taskp","task_id","eq_id","status_name","date_s","name_op_dop","name_type_op","code_op","name_op","eq_source","eq_target","json_file","idconfig"};
         int S[]={48,46,58,62,83,127,187,103,50,150,50,50,180,50};
     V.CAPTION=C;
     V.FIELD=F;    
     V.FSIZE=S;
    }
    
   @Override
    public  String PREV_QUERY(Gridr GRID) {//Формирование строки запроса
    String SELE="SELECT *  FROM log_task_id_v ORDER BY id DESC";
    return SELE;
  }
    
   @Override
    public String PREV_QUERY_REC(Gridr GRID) {// для таблиц получение запроса для одиночной записи
        V.SELE = "SELECT *  FROM log_task_id WHERE ПОЛЕ-КЛЮЧ" +A.GETVALSQL(AL1+".ПОЛЕ-КЛЮЧ");// для вызова при редактировании
        return V.SELE;
    }
    
    @Override
    public void LOC_ABOUT() {//Расположение объектов относительно друг друга
      if (G[0].SCROLL!=null) {
            G[0].SCROLL.setBounds(1, 1, this.getWidth()-20, this.getHeight()-80);
        }        
     locate(B[0],null,V.LOC_LEFT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
     locate(B[1],B[0],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;  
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
     public void CHANGERECNO(Gridr GRID,int row,int rec)   {//выполняется при изменении записи в гриде
     }
    
   @Override
    public void CLICK_ALL(String name) {//нажатие мышки на объекты формы
         if ("B0".equals(name)) {//Для кнопки BO
          if (P.MESSYESNO("Удалить все записи логирования ?")!=0) {
              return ;
          }
            V.SELE = "" ;
            V.SELE=V.SELE+"DELETE FROM log_task_id  ;"+"\n";
            if (P.SQLEXECUT(V.SELE)!=true){ return ;}
            QUERY(G[0]);             
            G[0].SETFOCUS();            
           }
    }
    
    
    
    
    
    
     }//окнчание класса
