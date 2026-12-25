// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link CreateDataImportOrderRequest} extends {@link RequestModel}
 *
 * <p>CreateDataImportOrderRequest</p>
 */
public class CreateDataImportOrderRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AttachmentKey")
    private String attachmentKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Comment")
    @com.aliyun.core.annotation.Validation(required = true)
    private String comment;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Param")
    @com.aliyun.core.annotation.Validation(required = true)
    private Param param;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RealLoginUserUid")
    private String realLoginUserUid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RelatedUserList")
    private java.util.List<Long> relatedUserList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tid")
    @com.aliyun.core.annotation.Validation(minimum = 1)
    private Long tid;

    private CreateDataImportOrderRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.attachmentKey = builder.attachmentKey;
        this.comment = builder.comment;
        this.param = builder.param;
        this.realLoginUserUid = builder.realLoginUserUid;
        this.relatedUserList = builder.relatedUserList;
        this.tid = builder.tid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDataImportOrderRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return attachmentKey
     */
    public String getAttachmentKey() {
        return this.attachmentKey;
    }

    /**
     * @return comment
     */
    public String getComment() {
        return this.comment;
    }

    /**
     * @return param
     */
    public Param getParam() {
        return this.param;
    }

    /**
     * @return realLoginUserUid
     */
    public String getRealLoginUserUid() {
        return this.realLoginUserUid;
    }

    /**
     * @return relatedUserList
     */
    public java.util.List<Long> getRelatedUserList() {
        return this.relatedUserList;
    }

    /**
     * @return tid
     */
    public Long getTid() {
        return this.tid;
    }

    public static final class Builder extends Request.Builder<CreateDataImportOrderRequest, Builder> {
        private String regionId; 
        private String attachmentKey; 
        private String comment; 
        private Param param; 
        private String realLoginUserUid; 
        private java.util.List<Long> relatedUserList; 
        private Long tid; 

        private Builder() {
            super();
        } 

        private Builder(CreateDataImportOrderRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.attachmentKey = request.attachmentKey;
            this.comment = request.comment;
            this.param = request.param;
            this.realLoginUserUid = request.realLoginUserUid;
            this.relatedUserList = request.relatedUserList;
            this.tid = request.tid;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The attachment key of the ticket, which is used to supplement the ticket information. You can call the <a href="https://help.aliyun.com/document_detail/206069.html">GetUserUploadFileJob</a> operation to obtain the value of this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>order_attachment.txt</p>
         */
        public Builder attachmentKey(String attachmentKey) {
            this.putQueryParameter("AttachmentKey", attachmentKey);
            this.attachmentKey = attachmentKey;
            return this;
        }

        /**
         * <p>The business background of the data import, which helps reduce communication costs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder comment(String comment) {
            this.putQueryParameter("Comment", comment);
            this.comment = comment;
            return this;
        }

        /**
         * <p>The ticket parameters.</p>
         * <p>This parameter is required.</p>
         */
        public Builder param(Param param) {
            String paramShrink = shrink(param, "Param", "json");
            this.putQueryParameter("Param", paramShrink);
            this.param = param;
            return this;
        }

        /**
         * <p>The UID of the Alibaba Cloud account that actually calls the API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>21400447956867****</p>
         */
        public Builder realLoginUserUid(String realLoginUserUid) {
            this.putQueryParameter("RealLoginUserUid", realLoginUserUid);
            this.realLoginUserUid = realLoginUserUid;
            return this;
        }

        /**
         * <p>The list of relevant users.</p>
         */
        public Builder relatedUserList(java.util.List<Long> relatedUserList) {
            String relatedUserListShrink = shrink(relatedUserList, "RelatedUserList", "json");
            this.putQueryParameter("RelatedUserList", relatedUserListShrink);
            this.relatedUserList = relatedUserList;
            return this;
        }

        /**
         * <p>The tenant ID. You can call the <a href="https://help.aliyun.com/document_detail/198073.html">GetUserActiveTenant</a> or <a href="https://help.aliyun.com/document_detail/198074.html">ListUserTenants</a> operation to obtain the value of this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>3***</p>
         */
        public Builder tid(Long tid) {
            this.putQueryParameter("Tid", tid);
            this.tid = tid;
            return this;
        }

        @Override
        public CreateDataImportOrderRequest build() {
            return new CreateDataImportOrderRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateDataImportOrderRequest} extends {@link TeaModel}
     *
     * <p>CreateDataImportOrderRequest</p>
     */
    public static class DbItemList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DbId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long dbId;

        @com.aliyun.core.annotation.NameInMap("Logic")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean logic;

        private DbItemList(Builder builder) {
            this.dbId = builder.dbId;
            this.logic = builder.logic;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DbItemList create() {
            return builder().build();
        }

        /**
         * @return dbId
         */
        public Long getDbId() {
            return this.dbId;
        }

        /**
         * @return logic
         */
        public Boolean getLogic() {
            return this.logic;
        }

        public static final class Builder {
            private Long dbId; 
            private Boolean logic; 

            private Builder() {
            } 

            private Builder(DbItemList model) {
                this.dbId = model.dbId;
                this.logic = model.logic;
            } 

            /**
             * <p>The ID of the database. Databases are classified into physical databases and logical databases:</p>
             * <ul>
             * <li>Physical database ID: You can call the <a href="https://help.aliyun.com/document_detail/141873.html">ListDatabases</a> or <a href="https://help.aliyun.com/document_detail/141876.html">SearchDatabase</a> operation to obtain the value of this parameter.</li>
             * <li>Logical database ID: You can call the <a href="https://help.aliyun.com/document_detail/141874.html">ListLogicDatabases</a> or <a href="https://help.aliyun.com/document_detail/141876.html">SearchDatabase</a> operation to obtain the value of this parameter.</li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1860****</p>
             */
            public Builder dbId(Long dbId) {
                this.dbId = dbId;
                return this;
            }

            /**
             * <p>Specifies whether the database is a logical database. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: The database is a logical database.</li>
             * <li><strong>false</strong>: The database is a physical database.</li>
             * </ul>
             * <blockquote>
             * <p>If you set this parameter to <strong>true</strong>, the destination database must be a logical database.</p>
             * </blockquote>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder logic(Boolean logic) {
                this.logic = logic;
                return this;
            }

            public DbItemList build() {
                return new DbItemList(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateDataImportOrderRequest} extends {@link TeaModel}
     *
     * <p>CreateDataImportOrderRequest</p>
     */
    public static class Param extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttachmentName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String attachmentName;

        @com.aliyun.core.annotation.NameInMap("Classify")
        private String classify;

        @com.aliyun.core.annotation.NameInMap("CsvFirstRowIsColumnDef")
        private Boolean csvFirstRowIsColumnDef;

        @com.aliyun.core.annotation.NameInMap("DbItemList")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<DbItemList> dbItemList;

        @com.aliyun.core.annotation.NameInMap("ExecMode")
        private String execMode;

        @com.aliyun.core.annotation.NameInMap("FileEncoding")
        private String fileEncoding;

        @com.aliyun.core.annotation.NameInMap("FileType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String fileType;

        @com.aliyun.core.annotation.NameInMap("IgnoreError")
        private Boolean ignoreError;

        @com.aliyun.core.annotation.NameInMap("ImportMode")
        private String importMode;

        @com.aliyun.core.annotation.NameInMap("InsertType")
        private String insertType;

        @com.aliyun.core.annotation.NameInMap("RollbackAttachmentName")
        private String rollbackAttachmentName;

        @com.aliyun.core.annotation.NameInMap("RollbackSQL")
        private String rollbackSQL;

        @com.aliyun.core.annotation.NameInMap("RollbackSqlType")
        private String rollbackSqlType;

        @com.aliyun.core.annotation.NameInMap("TableName")
        private String tableName;

        private Param(Builder builder) {
            this.attachmentName = builder.attachmentName;
            this.classify = builder.classify;
            this.csvFirstRowIsColumnDef = builder.csvFirstRowIsColumnDef;
            this.dbItemList = builder.dbItemList;
            this.execMode = builder.execMode;
            this.fileEncoding = builder.fileEncoding;
            this.fileType = builder.fileType;
            this.ignoreError = builder.ignoreError;
            this.importMode = builder.importMode;
            this.insertType = builder.insertType;
            this.rollbackAttachmentName = builder.rollbackAttachmentName;
            this.rollbackSQL = builder.rollbackSQL;
            this.rollbackSqlType = builder.rollbackSqlType;
            this.tableName = builder.tableName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Param create() {
            return builder().build();
        }

        /**
         * @return attachmentName
         */
        public String getAttachmentName() {
            return this.attachmentName;
        }

        /**
         * @return classify
         */
        public String getClassify() {
            return this.classify;
        }

        /**
         * @return csvFirstRowIsColumnDef
         */
        public Boolean getCsvFirstRowIsColumnDef() {
            return this.csvFirstRowIsColumnDef;
        }

        /**
         * @return dbItemList
         */
        public java.util.List<DbItemList> getDbItemList() {
            return this.dbItemList;
        }

        /**
         * @return execMode
         */
        public String getExecMode() {
            return this.execMode;
        }

        /**
         * @return fileEncoding
         */
        public String getFileEncoding() {
            return this.fileEncoding;
        }

        /**
         * @return fileType
         */
        public String getFileType() {
            return this.fileType;
        }

        /**
         * @return ignoreError
         */
        public Boolean getIgnoreError() {
            return this.ignoreError;
        }

        /**
         * @return importMode
         */
        public String getImportMode() {
            return this.importMode;
        }

        /**
         * @return insertType
         */
        public String getInsertType() {
            return this.insertType;
        }

        /**
         * @return rollbackAttachmentName
         */
        public String getRollbackAttachmentName() {
            return this.rollbackAttachmentName;
        }

        /**
         * @return rollbackSQL
         */
        public String getRollbackSQL() {
            return this.rollbackSQL;
        }

        /**
         * @return rollbackSqlType
         */
        public String getRollbackSqlType() {
            return this.rollbackSqlType;
        }

        /**
         * @return tableName
         */
        public String getTableName() {
            return this.tableName;
        }

        public static final class Builder {
            private String attachmentName; 
            private String classify; 
            private Boolean csvFirstRowIsColumnDef; 
            private java.util.List<DbItemList> dbItemList; 
            private String execMode; 
            private String fileEncoding; 
            private String fileType; 
            private Boolean ignoreError; 
            private String importMode; 
            private String insertType; 
            private String rollbackAttachmentName; 
            private String rollbackSQL; 
            private String rollbackSqlType; 
            private String tableName; 

            private Builder() {
            } 

            private Builder(Param model) {
                this.attachmentName = model.attachmentName;
                this.classify = model.classify;
                this.csvFirstRowIsColumnDef = model.csvFirstRowIsColumnDef;
                this.dbItemList = model.dbItemList;
                this.execMode = model.execMode;
                this.fileEncoding = model.fileEncoding;
                this.fileType = model.fileType;
                this.ignoreError = model.ignoreError;
                this.importMode = model.importMode;
                this.insertType = model.insertType;
                this.rollbackAttachmentName = model.rollbackAttachmentName;
                this.rollbackSQL = model.rollbackSQL;
                this.rollbackSqlType = model.rollbackSqlType;
                this.tableName = model.tableName;
            } 

            /**
             * <p>The attachment key of the imported data. You can call the <a href="https://help.aliyun.com/document_detail/206069.html">GetUserUploadFileJob</a> operation to obtain the value of this parameter.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>upload_big_file_test_orders</p>
             */
            public Builder attachmentName(String attachmentName) {
                this.attachmentName = attachmentName;
                return this;
            }

            /**
             * <p>The reason for the data import.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder classify(String classify) {
                this.classify = classify;
                return this;
            }

            /**
             * <p>Specifies whether the first row of the CSV file contains column names. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: The first row of the CSV file contains column names.</li>
             * <li><strong>false</strong>: The first row of the CSV file contains data.</li>
             * </ul>
             * <blockquote>
             * <p>If <strong>FileType</strong> is set to <strong>CSV</strong>, this parameter is required.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder csvFirstRowIsColumnDef(Boolean csvFirstRowIsColumnDef) {
                this.csvFirstRowIsColumnDef = csvFirstRowIsColumnDef;
                return this;
            }

            /**
             * <p>The list of databases to which data is to be imported. Currently, you can import data to only one database at a time.</p>
             * <p>This parameter is required.</p>
             */
            public Builder dbItemList(java.util.List<DbItemList> dbItemList) {
                this.dbItemList = dbItemList;
                return this;
            }

            /**
             * <p>The execution method of the ticket. Valid values:</p>
             * <ul>
             * <li><strong>COMMITOR</strong>: The submitter executes the ticket after the ticket is approved.</li>
             * <li><strong>AUTO</strong>: The ticket is automatically executed after it is approved.</li>
             * <li><strong>LAST_AUDITOR</strong>: The last approver executes the ticket after the ticket is approved.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>COMMITOR</p>
             */
            public Builder execMode(String execMode) {
                this.execMode = execMode;
                return this;
            }

            /**
             * <p>The encoding format of the file. Valid values:</p>
             * <ul>
             * <li><strong>AUTO</strong>: Automatic recognition.</li>
             * <li><strong>UTF-8</strong>: UTF-8 encoding.</li>
             * <li><strong>GBK</strong>: GBK encoding.</li>
             * <li><strong>ISO-8859-1</strong>: ISO-8859-1 encoding.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>AUTO</p>
             */
            public Builder fileEncoding(String fileEncoding) {
                this.fileEncoding = fileEncoding;
                return this;
            }

            /**
             * <p>The type of the file. Valid values:</p>
             * <ul>
             * <li><strong>SQL</strong>: SQL file.</li>
             * <li><strong>CSV</strong>: CSV file.</li>
             * <li><strong>EXCEL</strong>: Excel file.</li>
             * <li><strong>JSON</strong>: JSON file. Only specific databases, such as MongoDB, support JSON files.</li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>CSV</p>
             */
            public Builder fileType(String fileType) {
                this.fileType = fileType;
                return this;
            }

            /**
             * <p>Specifies whether to ignore errors. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: Ignores errors. If an error occurs, the failed SQL script is skipped and the execution continues.</li>
             * <li><strong>false</strong>: Does not ignore errors. If an error occurs, the subsequent SQL scripts are interrupted and no longer executed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder ignoreError(Boolean ignoreError) {
                this.ignoreError = ignoreError;
                return this;
            }

            /**
             * <p>The import mode. Valid values:</p>
             * <ul>
             * <li><strong>FAST_MODE</strong>: Fast mode. The file is read during the execution phase, and the SQL statements are directly executed in the specified destination database. This mode has lower security than the safe mode but higher execution efficiency.</li>
             * <li><strong>SAFE_MODE</strong>: Safe mode. The file is parsed during the precheck phase, and the SQL or CSV data is cached in the database. During the execution phase, the data is read from the cache and executed in the specified destination database. This mode has higher security but lower execution efficiency than the fast mode.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>FAST_MODE</p>
             */
            public Builder importMode(String importMode) {
                this.importMode = importMode;
                return this;
            }

            /**
             * <p>The insert type. Valid values:</p>
             * <ul>
             * <li><strong>INSERT</strong>: The database checks the primary key when data is inserted. If a duplicate primary key exists, an error is reported.</li>
             * <li><strong>INSERT_IGNORE</strong>: If an identical record already exists in the table, the new data is ignored.</li>
             * <li><strong>REPLACE_INTO</strong>: If a row of data already exists in the table based on the primary key or unique index, the existing row is deleted before the new data is inserted.</li>
             * </ul>
             * <blockquote>
             * <p>If <strong>FileType</strong> is set to <strong>CSV</strong>, this parameter is required.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>INSERT</p>
             */
            public Builder insertType(String insertType) {
                this.insertType = insertType;
                return this;
            }

            /**
             * <p>The attachment key of the rollback SQL statement. You can call the <a href="https://help.aliyun.com/document_detail/206069.html">GetUserUploadFileJob</a> operation to obtain the value of this parameter.</p>
             * <blockquote>
             * <p>If <strong>RollbackSqlType</strong> is set to <strong>ATTACHMENT</strong>, this parameter is required.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>rollback.sql</p>
             */
            public Builder rollbackAttachmentName(String rollbackAttachmentName) {
                this.rollbackAttachmentName = rollbackAttachmentName;
                return this;
            }

            /**
             * <p>The rollback SQL statement.</p>
             * <blockquote>
             * <p>If <strong>RollbackSqlType</strong> is set to <strong>TEXT</strong>, this parameter is required.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>empty</p>
             */
            public Builder rollbackSQL(String rollbackSQL) {
                this.rollbackSQL = rollbackSQL;
                return this;
            }

            /**
             * <p>The submission method of the rollback SQL statement. Valid values:</p>
             * <ul>
             * <li><strong>TEXT</strong>: Text.</li>
             * <li><strong>ATTACHMENT</strong>: Attachment.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>TEXT</p>
             */
            public Builder rollbackSqlType(String rollbackSqlType) {
                this.rollbackSqlType = rollbackSqlType;
                return this;
            }

            /**
             * <p>The name of the destination table to which data in the CSV file is imported.</p>
             * <blockquote>
             * <p>If <strong>FileType</strong> is set to <strong>CSV</strong>, this parameter is required.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>Table_text</p>
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            public Param build() {
                return new Param(this);
            } 

        } 

    }
}
