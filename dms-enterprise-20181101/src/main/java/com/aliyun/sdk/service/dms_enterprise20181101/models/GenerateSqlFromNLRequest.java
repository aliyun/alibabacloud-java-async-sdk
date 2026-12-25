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
 * {@link GenerateSqlFromNLRequest} extends {@link RequestModel}
 *
 * <p>GenerateSqlFromNLRequest</p>
 */
public class GenerateSqlFromNLRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DbId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dbId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Dialect")
    private String dialect;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Knowledge")
    private String knowledge;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Level")
    private String level;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Model")
    private String model;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Question")
    @com.aliyun.core.annotation.Validation(required = true)
    private String question;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RealLoginUserUid")
    private String realLoginUserUid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TableNames")
    private String tableNames;

    private GenerateSqlFromNLRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.dbId = builder.dbId;
        this.dialect = builder.dialect;
        this.knowledge = builder.knowledge;
        this.level = builder.level;
        this.model = builder.model;
        this.question = builder.question;
        this.realLoginUserUid = builder.realLoginUserUid;
        this.tableNames = builder.tableNames;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GenerateSqlFromNLRequest create() {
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
     * @return dbId
     */
    public String getDbId() {
        return this.dbId;
    }

    /**
     * @return dialect
     */
    public String getDialect() {
        return this.dialect;
    }

    /**
     * @return knowledge
     */
    public String getKnowledge() {
        return this.knowledge;
    }

    /**
     * @return level
     */
    public String getLevel() {
        return this.level;
    }

    /**
     * @return model
     */
    public String getModel() {
        return this.model;
    }

    /**
     * @return question
     */
    public String getQuestion() {
        return this.question;
    }

    /**
     * @return realLoginUserUid
     */
    public String getRealLoginUserUid() {
        return this.realLoginUserUid;
    }

    /**
     * @return tableNames
     */
    public String getTableNames() {
        return this.tableNames;
    }

    public static final class Builder extends Request.Builder<GenerateSqlFromNLRequest, Builder> {
        private String regionId; 
        private String dbId; 
        private String dialect; 
        private String knowledge; 
        private String level; 
        private String model; 
        private String question; 
        private String realLoginUserUid; 
        private String tableNames; 

        private Builder() {
            super();
        } 

        private Builder(GenerateSqlFromNLRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.dbId = request.dbId;
            this.dialect = request.dialect;
            this.knowledge = request.knowledge;
            this.level = request.level;
            this.model = request.model;
            this.question = request.question;
            this.realLoginUserUid = request.realLoginUserUid;
            this.tableNames = request.tableNames;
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
         * <p>The database ID. You can call the <a href="https://help.aliyun.com/document_detail/141873.html">ListDatabases</a> operation to obtain this ID.</p>
         * <p>The API operation uses the schema from this database to generate the SQL statement.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1***</p>
         */
        public Builder dbId(String dbId) {
            this.putQueryParameter("DbId", dbId);
            this.dbId = dbId;
            return this;
        }

        /**
         * <p>The SQL dialect. If unspecified, the system defaults to <code>MySQL</code> and generates a standard SQL statement.</p>
         * 
         * <strong>example:</strong>
         * <p>MySQL</p>
         */
        public Builder dialect(String dialect) {
            this.putQueryParameter("Dialect", dialect);
            this.dialect = dialect;
            return this;
        }

        /**
         * <p>Supplementary business information to help the model better understand the question.</p>
         * 
         * <strong>example:</strong>
         * <p>state&gt;0 indicates success</p>
         */
        public Builder knowledge(String knowledge) {
            this.putQueryParameter("Knowledge", knowledge);
            this.knowledge = knowledge;
            return this;
        }

        /**
         * <p>The processing level. The default value is <code>base</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>base</p>
         */
        public Builder level(String level) {
            this.putQueryParameter("Level", level);
            this.level = level;
            return this;
        }

        /**
         * <p>The Qwen series model to use.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-plus</p>
         */
        public Builder model(String model) {
            this.putQueryParameter("Model", model);
            this.model = model;
            return this;
        }

        /**
         * <p>The natural language question to convert into an SQL statement.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Query the number of user visits today</p>
         */
        public Builder question(String question) {
            this.putQueryParameter("Question", question);
            this.question = question;
            return this;
        }

        /**
         * <p>The Alibaba Cloud account ID of the user who calls the operation.</p>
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
         * <p>A comma-separated list of table names. If specified, the model uses only these tables to generate the SQL statement.</p>
         * 
         * <strong>example:</strong>
         * <p>users,orders</p>
         */
        public Builder tableNames(String tableNames) {
            this.putQueryParameter("TableNames", tableNames);
            this.tableNames = tableNames;
            return this;
        }

        @Override
        public GenerateSqlFromNLRequest build() {
            return new GenerateSqlFromNLRequest(this);
        } 

    } 

}
