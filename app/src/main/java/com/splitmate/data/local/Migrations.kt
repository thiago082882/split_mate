package com.splitmate.data.local

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

/** Converte valores REAL (reais) em INTEGER (centavos). SQLite não muda o tipo de coluna, então recria as tabelas. */
val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            """CREATE TABLE IF NOT EXISTS `expenses_new` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `category` TEXT NOT NULL, `totalAmountCents` INTEGER NOT NULL, `perPersonAmountCents` INTEGER NOT NULL, `people` INTEGER NOT NULL, `discount` INTEGER NOT NULL, `tax` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL)"""
        )
        db.execSQL(
            """INSERT INTO `expenses_new` SELECT `id`, `name`, `category`, CAST(ROUND(`totalAmount` * 100) AS INTEGER), CAST(ROUND(`perPersonAmount` * 100) AS INTEGER), `people`, `discount`, `tax`, `timestamp` FROM `expenses`"""
        )
        db.execSQL("""DROP TABLE `expenses`""")
        db.execSQL("""ALTER TABLE `expenses_new` RENAME TO `expenses`""")

        db.execSQL(
            """CREATE TABLE IF NOT EXISTS `notifications_new` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `expenseId` INTEGER NOT NULL, `title` TEXT NOT NULL, `body` TEXT NOT NULL, `categoryLabel` TEXT NOT NULL, `perPersonCents` INTEGER NOT NULL, `totalAmountCents` INTEGER NOT NULL, `people` INTEGER NOT NULL, `isRead` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL)"""
        )
        db.execSQL(
            """INSERT INTO `notifications_new` SELECT `id`, `expenseId`, `title`, `body`, `categoryLabel`, CAST(ROUND(`perPerson` * 100) AS INTEGER), CAST(ROUND(`totalAmount` * 100) AS INTEGER), `people`, `isRead`, `timestamp` FROM `notifications`"""
        )
        db.execSQL("""DROP TABLE `notifications`""")
        db.execSQL("""ALTER TABLE `notifications_new` RENAME TO `notifications`""")
    }
}
