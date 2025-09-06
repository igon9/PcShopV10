package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DB接続クラス
 * @author M.Takahashi
 */
public class MyConnection {
	/**
	 * データベースURL
	 */
	private final static String URL = "jdbc:postgresql://localhost:5432/pc_shop_db";
	
	/**
	 * 接続ユーザ
	 */
	private final static String USER = "shop_user";
	
	/**
	 * パスワード
	 */
	private final static String PASSWORD = "pshop_user";

	/**
	 * データベース接続を行い 接続情報を返す
	 * @return 接続情報 (Connection)
	 * @throws SQLException
	 * @throws ClassNotFoundException 
	 */
	public static Connection getConnection() throws SQLException, ClassNotFoundException {

		// JDBCドライバの読み込み
		Class.forName("org.postgresql.Driver");

		return DriverManager.getConnection(URL, USER, PASSWORD);

	}

}
