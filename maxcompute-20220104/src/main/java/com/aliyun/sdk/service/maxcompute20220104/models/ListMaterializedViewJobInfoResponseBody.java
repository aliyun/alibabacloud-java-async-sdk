// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link ListMaterializedViewJobInfoResponseBody} extends {@link TeaModel}
 *
 * <p>ListMaterializedViewJobInfoResponseBody</p>
 */
public class ListMaterializedViewJobInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListMaterializedViewJobInfoResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListMaterializedViewJobInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return httpCode
     */
    public Integer getHttpCode() {
        return this.httpCode;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMsg; 
        private Integer httpCode; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListMaterializedViewJobInfoResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The details and pagination information of materialized view jobs.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidArgument</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>The specified parameter is invalid.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The unique identifier of the API request. Provide this identifier when troubleshooting API call issues.</p>
         * 
         * <strong>example:</strong>
         * <p>0be3e0aa16667684362147582e038f</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListMaterializedViewJobInfoResponseBody build() {
            return new ListMaterializedViewJobInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListMaterializedViewJobInfoResponseBody} extends {@link TeaModel}
     *
     * <p>ListMaterializedViewJobInfoResponseBody</p>
     */
    public static class MaterializedViewJobInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("costCalculation")
        private Long costCalculation;

        @com.aliyun.core.annotation.NameInMap("costCu")
        private Double costCu;

        @com.aliyun.core.annotation.NameInMap("costTime")
        private Long costTime;

        @com.aliyun.core.annotation.NameInMap("extNodeId")
        private String extNodeId;

        @com.aliyun.core.annotation.NameInMap("extProjectId")
        private String extProjectId;

        @com.aliyun.core.annotation.NameInMap("extTaskId")
        private String extTaskId;

        @com.aliyun.core.annotation.NameInMap("instId")
        private String instId;

        @com.aliyun.core.annotation.NameInMap("mvName")
        private String mvName;

        @com.aliyun.core.annotation.NameInMap("mvProject")
        private String mvProject;

        @com.aliyun.core.annotation.NameInMap("mvSchema")
        private String mvSchema;

        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("savedCalculation")
        private Long savedCalculation;

        @com.aliyun.core.annotation.NameInMap("savedCu")
        private Double savedCu;

        @com.aliyun.core.annotation.NameInMap("savedTime")
        private Long savedTime;

        @com.aliyun.core.annotation.NameInMap("tenantId")
        @Deprecated
        private String tenantId;

        private MaterializedViewJobInfoList(Builder builder) {
            this.costCalculation = builder.costCalculation;
            this.costCu = builder.costCu;
            this.costTime = builder.costTime;
            this.extNodeId = builder.extNodeId;
            this.extProjectId = builder.extProjectId;
            this.extTaskId = builder.extTaskId;
            this.instId = builder.instId;
            this.mvName = builder.mvName;
            this.mvProject = builder.mvProject;
            this.mvSchema = builder.mvSchema;
            this.project = builder.project;
            this.savedCalculation = builder.savedCalculation;
            this.savedCu = builder.savedCu;
            this.savedTime = builder.savedTime;
            this.tenantId = builder.tenantId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MaterializedViewJobInfoList create() {
            return builder().build();
        }

        /**
         * @return costCalculation
         */
        public Long getCostCalculation() {
            return this.costCalculation;
        }

        /**
         * @return costCu
         */
        public Double getCostCu() {
            return this.costCu;
        }

        /**
         * @return costTime
         */
        public Long getCostTime() {
            return this.costTime;
        }

        /**
         * @return extNodeId
         */
        public String getExtNodeId() {
            return this.extNodeId;
        }

        /**
         * @return extProjectId
         */
        public String getExtProjectId() {
            return this.extProjectId;
        }

        /**
         * @return extTaskId
         */
        public String getExtTaskId() {
            return this.extTaskId;
        }

        /**
         * @return instId
         */
        public String getInstId() {
            return this.instId;
        }

        /**
         * @return mvName
         */
        public String getMvName() {
            return this.mvName;
        }

        /**
         * @return mvProject
         */
        public String getMvProject() {
            return this.mvProject;
        }

        /**
         * @return mvSchema
         */
        public String getMvSchema() {
            return this.mvSchema;
        }

        /**
         * @return project
         */
        public String getProject() {
            return this.project;
        }

        /**
         * @return savedCalculation
         */
        public Long getSavedCalculation() {
            return this.savedCalculation;
        }

        /**
         * @return savedCu
         */
        public Double getSavedCu() {
            return this.savedCu;
        }

        /**
         * @return savedTime
         */
        public Long getSavedTime() {
            return this.savedTime;
        }

        /**
         * @return tenantId
         */
        public String getTenantId() {
            return this.tenantId;
        }

        public static final class Builder {
            private Long costCalculation; 
            private Double costCu; 
            private Long costTime; 
            private String extNodeId; 
            private String extProjectId; 
            private String extTaskId; 
            private String instId; 
            private String mvName; 
            private String mvProject; 
            private String mvSchema; 
            private String project; 
            private Long savedCalculation; 
            private Double savedCu; 
            private Long savedTime; 
            private String tenantId; 

            private Builder() {
            } 

            private Builder(MaterializedViewJobInfoList model) {
                this.costCalculation = model.costCalculation;
                this.costCu = model.costCu;
                this.costTime = model.costTime;
                this.extNodeId = model.extNodeId;
                this.extProjectId = model.extProjectId;
                this.extTaskId = model.extTaskId;
                this.instId = model.instId;
                this.mvName = model.mvName;
                this.mvProject = model.mvProject;
                this.mvSchema = model.mvSchema;
                this.project = model.project;
                this.savedCalculation = model.savedCalculation;
                this.savedCu = model.savedCu;
                this.savedTime = model.savedTime;
                this.tenantId = model.tenantId;
            } 

            /**
             * <p>The computation volume consumed by the job, which is calculated by multiplying the scanned data volume by the complexity.</p>
             * 
             * <strong>example:</strong>
             * <p>5368709120</p>
             */
            public Builder costCalculation(Long costCalculation) {
                this.costCalculation = costCalculation;
                return this;
            }

            /**
             * <p>The amount of compute resources consumed by the job, in CU hours.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder costCu(Double costCu) {
                this.costCu = costCu;
                return this;
            }

            /**
             * <p>The running duration of the job, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>420</p>
             */
            public Builder costTime(Long costTime) {
                this.costTime = costTime;
                return this;
            }

            /**
             * <p>The node ID in the external scheduling system. This field can be omitted if no scheduling node is associated.</p>
             * 
             * <strong>example:</strong>
             * <p>12345678</p>
             */
            public Builder extNodeId(String extNodeId) {
                this.extNodeId = extNodeId;
                return this;
            }

            /**
             * <p>The project ID in the external scheduling system. This field can be omitted if no scheduling project is associated.</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder extProjectId(String extProjectId) {
                this.extProjectId = extProjectId;
                return this;
            }

            /**
             * <p>The task ID in the external scheduling system. This field can be omitted if no scheduling task is associated.</p>
             * 
             * <strong>example:</strong>
             * <p>87654321</p>
             */
            public Builder extTaskId(String extTaskId) {
                this.extTaskId = extTaskId;
                return this;
            }

            /**
             * <p>The ID of the job instance that uses the materialized view.</p>
             * 
             * <strong>example:</strong>
             * <p>20261120000000000g1a2b3c4</p>
             */
            public Builder instId(String instId) {
                this.instId = instId;
                return this;
            }

            /**
             * <p>The name of the materialized view.</p>
             * 
             * <strong>example:</strong>
             * <p>mv_sales_daily</p>
             */
            public Builder mvName(String mvName) {
                this.mvName = mvName;
                return this;
            }

            /**
             * <p>The name of the MaxCompute project.</p>
             * 
             * <strong>example:</strong>
             * <p>example_project</p>
             */
            public Builder mvProject(String mvProject) {
                this.mvProject = mvProject;
                return this;
            }

            /**
             * <p>The name of the schema to which the materialized view belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder mvSchema(String mvSchema) {
                this.mvSchema = mvSchema;
                return this;
            }

            /**
             * <p>The project to which the job instance belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>example_project</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The computation volume saved by using the materialized view, which is calculated by multiplying the scanned data volume by the complexity.</p>
             * 
             * <strong>example:</strong>
             * <p>1073741824</p>
             */
            public Builder savedCalculation(Long savedCalculation) {
                this.savedCalculation = savedCalculation;
                return this;
            }

            /**
             * <p>The amount of compute resources saved by using the view, in CU hours.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder savedCu(Double savedCu) {
                this.savedCu = savedCu;
                return this;
            }

            /**
             * <p>The job running duration saved by using the materialized view, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>120</p>
             */
            public Builder savedTime(Long savedTime) {
                this.savedTime = savedTime;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder tenantId(String tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public MaterializedViewJobInfoList build() {
                return new MaterializedViewJobInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListMaterializedViewJobInfoResponseBody} extends {@link TeaModel}
     *
     * <p>ListMaterializedViewJobInfoResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("materializedViewJobInfoList")
        private java.util.List<MaterializedViewJobInfoList> materializedViewJobInfoList;

        @com.aliyun.core.annotation.NameInMap("pageNumber")
        private Long pageNumber;

        @com.aliyun.core.annotation.NameInMap("pageSize")
        private Long pageSize;

        @com.aliyun.core.annotation.NameInMap("totalCount")
        private Long totalCount;

        private Data(Builder builder) {
            this.materializedViewJobInfoList = builder.materializedViewJobInfoList;
            this.pageNumber = builder.pageNumber;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return materializedViewJobInfoList
         */
        public java.util.List<MaterializedViewJobInfoList> getMaterializedViewJobInfoList() {
            return this.materializedViewJobInfoList;
        }

        /**
         * @return pageNumber
         */
        public Long getPageNumber() {
            return this.pageNumber;
        }

        /**
         * @return pageSize
         */
        public Long getPageSize() {
            return this.pageSize;
        }

        /**
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<MaterializedViewJobInfoList> materializedViewJobInfoList; 
            private Long pageNumber; 
            private Long pageSize; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.materializedViewJobInfoList = model.materializedViewJobInfoList;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The jobs that use the materialized view and the associated benefits.</p>
             */
            public Builder materializedViewJobInfoList(java.util.List<MaterializedViewJobInfoList> materializedViewJobInfoList) {
                this.materializedViewJobInfoList = materializedViewJobInfoList;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Long pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The current number of entries per page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Long pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of records that meet the specified conditions.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
