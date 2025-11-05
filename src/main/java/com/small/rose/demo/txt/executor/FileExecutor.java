package com.small.rose.demo.txt.executor;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * @Project : easy-txt
 * @Author : small-rose
 * @Description : [ FileReadExecutor ] 说明：无
 * @Function :  功能说明：无
 * @Date ：2022/9/8 11:03
 * @Version ： 1.0
 **/
public interface FileExecutor {

    void execute()  throws IOException;


    /**
     *  首行 添加 BEG
     * @param file
     */
    void addBegin(File file);
    /**
     *  首行 添加 BEG
     * @param file
     */
    void addEnd(File file);


    <T> void execute(File file, List<T> data) throws IOException;


    List<File> getFileNameList();

    /**
     * 删除模板文件
      */
    void delTemplate();

}
