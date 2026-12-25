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
 * {@link KnowledgeBaseVO} extends {@link TeaModel}
 *
 * <p>KnowledgeBaseVO</p>
 */
public class KnowledgeBaseVO extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Category")
    private String category;

    @com.aliyun.core.annotation.NameInMap("Confidence")
    private Double confidence;

    @com.aliyun.core.annotation.NameInMap("DbId")
    private Integer dbId;

    @com.aliyun.core.annotation.NameInMap("DbName")
    private String dbName;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("EntityId")
    private Long entityId;

    @com.aliyun.core.annotation.NameInMap("Env")
    private String env;

    @com.aliyun.core.annotation.NameInMap("Expr")
    private String expr;

    @com.aliyun.core.annotation.NameInMap("GmtCreate")
    private String gmtCreate;

    @com.aliyun.core.annotation.NameInMap("InstanceName")
    private String instanceName;

    @com.aliyun.core.annotation.NameInMap("IsDelete")
    private Boolean isDelete;

    @com.aliyun.core.annotation.NameInMap("KnowledgeId")
    private String knowledgeId;

    @com.aliyun.core.annotation.NameInMap("KnowledgeType")
    private String knowledgeType;

    @com.aliyun.core.annotation.NameInMap("LevelType")
    private String levelType;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("OldDescription")
    private String oldDescription;

    @com.aliyun.core.annotation.NameInMap("OldSummary")
    private String oldSummary;

    @com.aliyun.core.annotation.NameInMap("ParseDesc")
    private String parseDesc;

    @com.aliyun.core.annotation.NameInMap("ReasoningLogic")
    private String reasoningLogic;

    @com.aliyun.core.annotation.NameInMap("RelationType")
    private String relationType;

    @com.aliyun.core.annotation.NameInMap("ShowType")
    private String showType;

    @com.aliyun.core.annotation.NameInMap("Summary")
    private String summary;

    @com.aliyun.core.annotation.NameInMap("TableName")
    private String tableName;

    private KnowledgeBaseVO(Builder builder) {
        this.category = builder.category;
        this.confidence = builder.confidence;
        this.dbId = builder.dbId;
        this.dbName = builder.dbName;
        this.description = builder.description;
        this.entityId = builder.entityId;
        this.env = builder.env;
        this.expr = builder.expr;
        this.gmtCreate = builder.gmtCreate;
        this.instanceName = builder.instanceName;
        this.isDelete = builder.isDelete;
        this.knowledgeId = builder.knowledgeId;
        this.knowledgeType = builder.knowledgeType;
        this.levelType = builder.levelType;
        this.name = builder.name;
        this.oldDescription = builder.oldDescription;
        this.oldSummary = builder.oldSummary;
        this.parseDesc = builder.parseDesc;
        this.reasoningLogic = builder.reasoningLogic;
        this.relationType = builder.relationType;
        this.showType = builder.showType;
        this.summary = builder.summary;
        this.tableName = builder.tableName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static KnowledgeBaseVO create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return category
     */
    public String getCategory() {
        return this.category;
    }

    /**
     * @return confidence
     */
    public Double getConfidence() {
        return this.confidence;
    }

    /**
     * @return dbId
     */
    public Integer getDbId() {
        return this.dbId;
    }

    /**
     * @return dbName
     */
    public String getDbName() {
        return this.dbName;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return entityId
     */
    public Long getEntityId() {
        return this.entityId;
    }

    /**
     * @return env
     */
    public String getEnv() {
        return this.env;
    }

    /**
     * @return expr
     */
    public String getExpr() {
        return this.expr;
    }

    /**
     * @return gmtCreate
     */
    public String getGmtCreate() {
        return this.gmtCreate;
    }

    /**
     * @return instanceName
     */
    public String getInstanceName() {
        return this.instanceName;
    }

    /**
     * @return isDelete
     */
    public Boolean getIsDelete() {
        return this.isDelete;
    }

    /**
     * @return knowledgeId
     */
    public String getKnowledgeId() {
        return this.knowledgeId;
    }

    /**
     * @return knowledgeType
     */
    public String getKnowledgeType() {
        return this.knowledgeType;
    }

    /**
     * @return levelType
     */
    public String getLevelType() {
        return this.levelType;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return oldDescription
     */
    public String getOldDescription() {
        return this.oldDescription;
    }

    /**
     * @return oldSummary
     */
    public String getOldSummary() {
        return this.oldSummary;
    }

    /**
     * @return parseDesc
     */
    public String getParseDesc() {
        return this.parseDesc;
    }

    /**
     * @return reasoningLogic
     */
    public String getReasoningLogic() {
        return this.reasoningLogic;
    }

    /**
     * @return relationType
     */
    public String getRelationType() {
        return this.relationType;
    }

    /**
     * @return showType
     */
    public String getShowType() {
        return this.showType;
    }

    /**
     * @return summary
     */
    public String getSummary() {
        return this.summary;
    }

    /**
     * @return tableName
     */
    public String getTableName() {
        return this.tableName;
    }

    public static final class Builder {
        private String category; 
        private Double confidence; 
        private Integer dbId; 
        private String dbName; 
        private String description; 
        private Long entityId; 
        private String env; 
        private String expr; 
        private String gmtCreate; 
        private String instanceName; 
        private Boolean isDelete; 
        private String knowledgeId; 
        private String knowledgeType; 
        private String levelType; 
        private String name; 
        private String oldDescription; 
        private String oldSummary; 
        private String parseDesc; 
        private String reasoningLogic; 
        private String relationType; 
        private String showType; 
        private String summary; 
        private String tableName; 

        private Builder() {
        } 

        private Builder(KnowledgeBaseVO model) {
            this.category = model.category;
            this.confidence = model.confidence;
            this.dbId = model.dbId;
            this.dbName = model.dbName;
            this.description = model.description;
            this.entityId = model.entityId;
            this.env = model.env;
            this.expr = model.expr;
            this.gmtCreate = model.gmtCreate;
            this.instanceName = model.instanceName;
            this.isDelete = model.isDelete;
            this.knowledgeId = model.knowledgeId;
            this.knowledgeType = model.knowledgeType;
            this.levelType = model.levelType;
            this.name = model.name;
            this.oldDescription = model.oldDescription;
            this.oldSummary = model.oldSummary;
            this.parseDesc = model.parseDesc;
            this.reasoningLogic = model.reasoningLogic;
            this.relationType = model.relationType;
            this.showType = model.showType;
            this.summary = model.summary;
            this.tableName = model.tableName;
        } 

        /**
         * <p>The category to which the knowledge belongs. For example, OBJECT indicates object knowledge.</p>
         * 
         * <strong>example:</strong>
         * <p>OBJECT</p>
         */
        public Builder category(String category) {
            this.category = category;
            return this;
        }

        /**
         * <p>The confidence score of the knowledge.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        public Builder confidence(Double confidence) {
            this.confidence = confidence;
            return this;
        }

        /**
         * <p>The ID of the database in DMS.</p>
         * 
         * <strong>example:</strong>
         * <p>101</p>
         */
        public Builder dbId(Integer dbId) {
            this.dbId = dbId;
            return this;
        }

        /**
         * <p>The name of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>business_db</p>
         */
        public Builder dbName(String dbName) {
            this.dbName = dbName;
            return this;
        }

        /**
         * <p>The detailed business description of the knowledge.</p>
         * 
         * <strong>example:</strong>
         * <p>Stores orders and their associated business information</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The ID of the entity corresponding to the knowledge. The meaning of the entity is determined by KnowledgeType.</p>
         * 
         * <strong>example:</strong>
         * <p>1001</p>
         */
        public Builder entityId(Long entityId) {
            this.entityId = entityId;
            return this;
        }

        /**
         * <p>The name of the environment to which the instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>product</p>
         */
        public Builder env(String env) {
            this.env = env;
            return this;
        }

        /**
         * <p>The expression corresponding to the knowledge. For table knowledge, it is the table name. For column knowledge, it is a combination of the table name and the column name. For SQL knowledge, it is the corresponding SQL expression.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        public Builder expr(String expr) {
            this.expr = expr;
            return this;
        }

        /**
         * <p>The creation time of the asset corresponding to the knowledge. The format is yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-22 10:00:00</p>
         */
        public Builder gmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }

        /**
         * <p>The name of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>Business database instance</p>
         */
        public Builder instanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }

        /**
         * <p>Specifies whether the knowledge is marked as deleted. Valid values:</p>
         * <ul>
         * <li>true: Deleted.</li>
         * <li>false: Not deleted.</li>
         * </ul>
         */
        public Builder isDelete(Boolean isDelete) {
            this.isDelete = isDelete;
            return this;
        }

        /**
         * <p>The knowledge identifier, which is generated by combining the knowledge display type with the corresponding entity identifier or expression.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE-orders</p>
         */
        public Builder knowledgeId(String knowledgeId) {
            this.knowledgeId = knowledgeId;
            return this;
        }

        /**
         * <p>The knowledge type. For example, TABLE indicates table knowledge, COLUMN indicates column knowledge, and DMS_SQL indicates SQL knowledge.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE</p>
         */
        public Builder knowledgeType(String knowledgeType) {
            this.knowledgeType = knowledgeType;
            return this;
        }

        /**
         * <p>The status of the knowledge. Valid values:</p>
         * <ul>
         * <li>to_completed: To be completed.</li>
         * <li>to_verify: To be verified.</li>
         * <li>verified: Verified.</li>
         * <li>verify_failed: Verification failed.</li>
         * <li>is_delete: Deleted.</li>
         * <li>unlocked: Unlocked.</li>
         * <li>locked: Locked.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>locked</p>
         */
        public Builder levelType(String levelType) {
            this.levelType = levelType;
            return this;
        }

        /**
         * <p>The name of the asset corresponding to the knowledge.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The knowledge description before the change.</p>
         * 
         * <strong>example:</strong>
         * <p>Stores order records</p>
         */
        public Builder oldDescription(String oldDescription) {
            this.oldDescription = oldDescription;
            return this;
        }

        /**
         * <p>The knowledge summary before the change, which is used to compare with the current summary.</p>
         * 
         * <strong>example:</strong>
         * <p>Order data</p>
         */
        public Builder oldSummary(String oldSummary) {
            this.oldSummary = oldSummary;
            return this;
        }

        /**
         * <p>The parsing result of the knowledge, which is stored as a JSON string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;confidence&quot;:80,&quot;reason&quot;:&quot;Identified order business based on table structure&quot;}</p>
         */
        public Builder parseDesc(String parseDesc) {
            this.parseDesc = parseDesc;
            return this;
        }

        /**
         * <p>The reasoning description for the knowledge generation or identification process.</p>
         * 
         * <strong>example:</strong>
         * <p>Identified the order business based on the table structure and column comments</p>
         */
        public Builder reasoningLogic(String reasoningLogic) {
            this.reasoningLogic = reasoningLogic;
            return this;
        }

        /**
         * <p>The association type between knowledge items.</p>
         * 
         * <strong>example:</strong>
         * <p>SQL</p>
         */
        public Builder relationType(String relationType) {
            this.relationType = relationType;
            return this;
        }

        /**
         * <p>The display type of the knowledge, such as TABLE, COLUMN, SQL, and SEG.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE</p>
         */
        public Builder showType(String showType) {
            this.showType = showType;
            return this;
        }

        /**
         * <p>The summary of the knowledge.</p>
         * 
         * <strong>example:</strong>
         * <p>Order business data</p>
         */
        public Builder summary(String summary) {
            this.summary = summary;
            return this;
        }

        /**
         * <p>The name of the table.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        public Builder tableName(String tableName) {
            this.tableName = tableName;
            return this;
        }

        public KnowledgeBaseVO build() {
            return new KnowledgeBaseVO(this);
        } 

    } 

}
