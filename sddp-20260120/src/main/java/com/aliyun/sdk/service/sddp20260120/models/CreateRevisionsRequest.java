// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sddp20260120.models;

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
 * {@link CreateRevisionsRequest} extends {@link RequestModel}
 *
 * <p>CreateRevisionsRequest</p>
 */
public class CreateRevisionsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsSyncReadOnlyResult")
    private Boolean isSyncReadOnlyResult;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RevisionList")
    private java.util.List<RevisionList> revisionList;

    private CreateRevisionsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.clientToken = builder.clientToken;
        this.isSyncReadOnlyResult = builder.isSyncReadOnlyResult;
        this.revisionList = builder.revisionList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateRevisionsRequest create() {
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
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return isSyncReadOnlyResult
     */
    public Boolean getIsSyncReadOnlyResult() {
        return this.isSyncReadOnlyResult;
    }

    /**
     * @return revisionList
     */
    public java.util.List<RevisionList> getRevisionList() {
        return this.revisionList;
    }

    public static final class Builder extends Request.Builder<CreateRevisionsRequest, Builder> {
        private String regionId; 
        private String clientToken; 
        private Boolean isSyncReadOnlyResult; 
        private java.util.List<RevisionList> revisionList; 

        private Builder() {
            super();
        } 

        private Builder(CreateRevisionsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.clientToken = request.clientToken;
            this.isSyncReadOnlyResult = request.isSyncReadOnlyResult;
            this.revisionList = request.revisionList;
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
         * <p><strong>[Deprecated]</strong></p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>Specifies whether to synchronize the changes to associated read-only instances. Default value: false.</p>
         */
        public Builder isSyncReadOnlyResult(Boolean isSyncReadOnlyResult) {
            this.putQueryParameter("IsSyncReadOnlyResult", isSyncReadOnlyResult);
            this.isSyncReadOnlyResult = isSyncReadOnlyResult;
            return this;
        }

        /**
         * <p>The list of detection results to be corrected. Each item corresponds to a column to be corrected. If the list is empty, no correction records are created.</p>
         */
        public Builder revisionList(java.util.List<RevisionList> revisionList) {
            this.putQueryParameter("RevisionList", revisionList);
            this.revisionList = revisionList;
            return this;
        }

        @Override
        public CreateRevisionsRequest build() {
            return new CreateRevisionsRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateRevisionsRequest} extends {@link TeaModel}
     *
     * <p>CreateRevisionsRequest</p>
     */
    public static class RevisionList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ColumnName")
        private String columnName;

        @com.aliyun.core.annotation.NameInMap("DataAssetSourceId")
        private String dataAssetSourceId;

        @com.aliyun.core.annotation.NameInMap("DataSourceName")
        private String dataSourceName;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("ProductCode")
        private String productCode;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("RevisionRiskLevelId")
        private Long revisionRiskLevelId;

        @com.aliyun.core.annotation.NameInMap("RevisionRuleId")
        private Long revisionRuleId;

        @com.aliyun.core.annotation.NameInMap("TableName")
        private String tableName;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private Long taskId;

        @com.aliyun.core.annotation.NameInMap("TemplateId")
        private Long templateId;

        private RevisionList(Builder builder) {
            this.columnName = builder.columnName;
            this.dataAssetSourceId = builder.dataAssetSourceId;
            this.dataSourceName = builder.dataSourceName;
            this.instanceId = builder.instanceId;
            this.productCode = builder.productCode;
            this.regionId = builder.regionId;
            this.revisionRiskLevelId = builder.revisionRiskLevelId;
            this.revisionRuleId = builder.revisionRuleId;
            this.tableName = builder.tableName;
            this.taskId = builder.taskId;
            this.templateId = builder.templateId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RevisionList create() {
            return builder().build();
        }

        /**
         * @return columnName
         */
        public String getColumnName() {
            return this.columnName;
        }

        /**
         * @return dataAssetSourceId
         */
        public String getDataAssetSourceId() {
            return this.dataAssetSourceId;
        }

        /**
         * @return dataSourceName
         */
        public String getDataSourceName() {
            return this.dataSourceName;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return productCode
         */
        public String getProductCode() {
            return this.productCode;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return revisionRiskLevelId
         */
        public Long getRevisionRiskLevelId() {
            return this.revisionRiskLevelId;
        }

        /**
         * @return revisionRuleId
         */
        public Long getRevisionRuleId() {
            return this.revisionRuleId;
        }

        /**
         * @return tableName
         */
        public String getTableName() {
            return this.tableName;
        }

        /**
         * @return taskId
         */
        public Long getTaskId() {
            return this.taskId;
        }

        /**
         * @return templateId
         */
        public Long getTemplateId() {
            return this.templateId;
        }

        public static final class Builder {
            private String columnName; 
            private String dataAssetSourceId; 
            private String dataSourceName; 
            private String instanceId; 
            private String productCode; 
            private String regionId; 
            private Long revisionRiskLevelId; 
            private Long revisionRuleId; 
            private String tableName; 
            private Long taskId; 
            private Long templateId; 

            private Builder() {
            } 

            private Builder(RevisionList model) {
                this.columnName = model.columnName;
                this.dataAssetSourceId = model.dataAssetSourceId;
                this.dataSourceName = model.dataSourceName;
                this.instanceId = model.instanceId;
                this.productCode = model.productCode;
                this.regionId = model.regionId;
                this.revisionRiskLevelId = model.revisionRiskLevelId;
                this.revisionRuleId = model.revisionRuleId;
                this.tableName = model.tableName;
                this.taskId = model.taskId;
                this.templateId = model.templateId;
            } 

            /**
             * <p>The name of the column.</p>
             * 
             * <strong>example:</strong>
             * <p>example_column</p>
             */
            public Builder columnName(String columnName) {
                this.columnName = columnName;
                return this;
            }

            /**
             * <p>The data source ID of the asset to be corrected. Specify the DataAssetSourceId from the detection results.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder dataAssetSourceId(String dataAssetSourceId) {
                this.dataAssetSourceId = dataAssetSourceId;
                return this;
            }

            /**
             * <p>The name of the database.</p>
             * 
             * <strong>example:</strong>
             * <p>SampleName</p>
             */
            public Builder dataSourceName(String dataSourceName) {
                this.dataSourceName = dataSourceName;
                return this;
            }

            /**
             * <p>The ID of the data asset instance.</p>
             * 
             * <strong>example:</strong>
             * <p>rm-example001</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The product name.</p>
             * 
             * <strong>example:</strong>
             * <p>RDS</p>
             */
            public Builder productCode(String productCode) {
                this.productCode = productCode;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-zhangjiakou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The ID of the risk level after correction. If not specified, the system determines the risk level based on the correction rule.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder revisionRiskLevelId(Long revisionRiskLevelId) {
                this.revisionRiskLevelId = revisionRiskLevelId;
                return this;
            }

            /**
             * <p>The ID of the detection rule to be used after correction.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder revisionRuleId(Long revisionRuleId) {
                this.revisionRuleId = revisionRuleId;
                return this;
            }

            /**
             * <p>The name of the table.</p>
             * 
             * <strong>example:</strong>
             * <p>example_table</p>
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            /**
             * <p>The ID of the task that generated the detection results to be corrected.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder taskId(Long taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The ID of the detection template used for correction. If not specified, the primary detection template of the current account is used.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder templateId(Long templateId) {
                this.templateId = templateId;
                return this;
            }

            public RevisionList build() {
                return new RevisionList(this);
            } 

        } 

    }
}
