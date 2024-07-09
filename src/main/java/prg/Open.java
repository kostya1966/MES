package prg;

public class Open{

    public static boolean RUN() { // ВЫГРУЗКА ДАННЫХ ПО СЕРВИСНЫМ КОММАНДАМ
        Boolean tf = true;
        tf = CONFIG();
        tf = VER_BASA();

        if (tf) {
            P.WRITE_INFO("Номер текущей конфигурации :"+ VMES.idConfig);
        }
        return tf;
    }

    public static boolean CONFIG() { // ВЫГРУЗКА ДАННЫХ ПО СИСТЕМНЫМ НАСТРОЙКАМ
        V.SELE="SELECT A.*  FROM CONFIG A WHERE ID="+ Var_Apl.idConfig;
        if  (P.SQLEXECT(V.SELE, "CONFIG",false)==null) {return false;};
        if (A.RECCOUNT("CONFIG")==0)     {
            P.MESSERR("Требуется настроить конфигурацию для номера "+ Var_Apl.idConfig);
            return false;
        }

        return true;
    }

    public static boolean VER_BASA() { // ВЫГРУЗКА ДАННЫХ ПО СИСТЕМНЫМ НАСТРОЙКАМ
        V.VER_BASE=1.0;
        return true;
    }


}
