// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link ListLogicalTablesRequest} extends {@link RequestModel}
 *
 * <p>ListLogicalTablesRequest</p>
 */
public class ListLogicalTablesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Env")
    private String env;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Query")
    private ListLogicalTablesRequestQuery query;

    private ListLogicalTablesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.env = builder.env;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.projectId = builder.projectId;
        this.query = builder.query;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListLogicalTablesRequest create() {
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
     * @return env
     */
    public String getEnv() {
        return this.env;
    }

    /**
     * @return opTenantId
     */
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    /**
     * @return opUserId
     */
    public String getOpUserId() {
        return this.opUserId;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    /**
     * @return query
     */
    public ListLogicalTablesRequestQuery getQuery() {
        return this.query;
    }

    public static final class Builder extends Request.Builder<ListLogicalTablesRequest, Builder> {
        private String regionId; 
        private String env; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 
        private ListLogicalTablesRequestQuery query; 

        private Builder() {
            super();
        } 

        private Builder(ListLogicalTablesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.env = request.env;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
            this.projectId = request.projectId;
            this.query = request.query;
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
         * <p>Optional. Default value: PROD. In basic mode, only PROD (production environment) is used. In standard mode, you can select DEV (development environment) or PROD (production environment). Use the same environment for list and detail queries.</p>
         * 
         * <strong>example:</strong>
         * <p>DEV</p>
         */
        public Builder env(String env) {
            this.putQueryParameter("Env", env);
            this.env = env;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opTenantId(Long opTenantId) {
            this.putQueryParameter("OpTenantId", opTenantId);
            this.opTenantId = opTenantId;
            return this;
        }

        /**
         * <p>The operator ID.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opUserId(String opUserId) {
            this.putQueryParameter("OpUserId", opUserId);
            this.opUserId = opUserId;
            return this;
        }

        /**
         * <p>Required. The ID of the target project that you have view permissions for. Reuse this ID when querying details.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        public Builder projectId(Long projectId) {
            this.putQueryParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        /**
         * <p>Optional. Pass pagination and filter conditions as a JSON object. If omitted, the first page is queried with 20 entries per page. Example: {&quot;TableType&quot;:&quot;FACT&quot;,&quot;SubTypes&quot;:[&quot;TRANSACTION_FACT&quot;],&quot;Page&quot;:1,&quot;PageSize&quot;:20}.</p>
         */
        public Builder query(ListLogicalTablesRequestQuery query) {
            String queryShrink = shrink(query, "Query", "json");
            this.putBodyParameter("Query", queryShrink);
            this.query = query;
            return this;
        }

        @Override
        public ListLogicalTablesRequest build() {
            return new ListLogicalTablesRequest(this);
        } 

    } 

    /**
     * 
     * {@link ListLogicalTablesRequest} extends {@link TeaModel}
     *
     * <p>ListLogicalTablesRequest</p>
     */
    public static class ListLogicalTablesRequestQuery extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DataDomainIds")
        private java.util.List<Long> dataDomainIds;

        @com.aliyun.core.annotation.NameInMap("DevStatuses")
        private java.util.List<String> devStatuses;

        @com.aliyun.core.annotation.NameInMap("Keyword")
        private String keyword;

        @com.aliyun.core.annotation.NameInMap("Page")
        private Integer page;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("PeriodTypes")
        private java.util.List<String> periodTypes;

        @com.aliyun.core.annotation.NameInMap("SubTypes")
        private java.util.List<String> subTypes;

        @com.aliyun.core.annotation.NameInMap("TableType")
        private String tableType;

        private ListLogicalTablesRequestQuery(Builder builder) {
            this.dataDomainIds = builder.dataDomainIds;
            this.devStatuses = builder.devStatuses;
            this.keyword = builder.keyword;
            this.page = builder.page;
            this.pageSize = builder.pageSize;
            this.periodTypes = builder.periodTypes;
            this.subTypes = builder.subTypes;
            this.tableType = builder.tableType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ListLogicalTablesRequestQuery create() {
            return builder().build();
        }

        /**
         * @return dataDomainIds
         */
        public java.util.List<Long> getDataDomainIds() {
            return this.dataDomainIds;
        }

        /**
         * @return devStatuses
         */
        public java.util.List<String> getDevStatuses() {
            return this.devStatuses;
        }

        /**
         * @return keyword
         */
        public String getKeyword() {
            return this.keyword;
        }

        /**
         * @return page
         */
        public Integer getPage() {
            return this.page;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return periodTypes
         */
        public java.util.List<String> getPeriodTypes() {
            return this.periodTypes;
        }

        /**
         * @return subTypes
         */
        public java.util.List<String> getSubTypes() {
            return this.subTypes;
        }

        /**
         * @return tableType
         */
        public String getTableType() {
            return this.tableType;
        }

        public static final class Builder {
            private java.util.List<Long> dataDomainIds; 
            private java.util.List<String> devStatuses; 
            private String keyword; 
            private Integer page; 
            private Integer pageSize; 
            private java.util.List<String> periodTypes; 
            private java.util.List<String> subTypes; 
            private String tableType; 

            private Builder() {
            } 

            private Builder(ListLogicalTablesRequestQuery model) {
                this.dataDomainIds = model.dataDomainIds;
                this.devStatuses = model.devStatuses;
                this.keyword = model.keyword;
                this.page = model.page;
                this.pageSize = model.pageSize;
                this.periodTypes = model.periodTypes;
                this.subTypes = model.subTypes;
                this.tableType = model.tableType;
            } 

            /**
             * <p>Optional. Pass an array of positive integer IDs for data domains to retain only tables in the selected data domains. If omitted or set to [], no data domain filtering is applied.</p>
             */
            public Builder dataDomainIds(java.util.List<Long> dataDomainIds) {
                this.dataDomainIds = dataDomainIds;
                return this;
            }

            /**
             * <p>Optional. Pass an array of development statuses. Valid values: DRAFT (draft), DEVELOPING (developing), SUBMITTING (submitting), and SUBMITTED (submitted). Example: [&quot;DRAFT&quot;,&quot;DEVELOPING&quot;]. If omitted or set to [], no status restriction is applied.</p>
             */
            public Builder devStatuses(java.util.List<String> devStatuses) {
                this.devStatuses = devStatuses;
                return this;
            }

            /**
             * <p>Optional. Enter a part of the English or Chinese name for fuzzy match. If omitted or only blank spaces are passed, no name filtering is applied.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0a</p>
             */
            public Builder keyword(String keyword) {
                this.keyword = keyword;
                return this;
            }

            /**
             * <p>Optional. The page number, starting from 1. Default value: 1. Increment Page by 1 for each subsequent page while keeping other filter conditions unchanged.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder page(Integer page) {
                this.page = page;
                return this;
            }

            /**
             * <p>Optional. The number of entries per page. Default value: 20. Both Page and PageSize must be positive integers, and their product must not exceed 2147483647.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>Optional. Pass an array of period type strings. Valid values: DAY (day), HOUR (hour), and MINUTE (minute). Example: [&quot;DAY&quot;,&quot;HOUR&quot;]. If omitted or set to [], no period type filtering is applied.</p>
             */
            public Builder periodTypes(java.util.List<String> periodTypes) {
                this.periodTypes = periodTypes;
                return this;
            }

            /**
             * <p>Optional. Pass an array of subtype strings. For DIM, valid values are NORMAL_DIM (normal), ENUM_DIM (enumeration), and VIRTUAL_DIM (virtual). For FACT, valid values are TRANSACTION_FACT (transaction), SNAPSHOT_FACT (snapshot), and ACCUMULATING_FACT (accumulating). If TableType is specified at the same time, all elements must belong to that type. If omitted or set to [], no subtype filtering is applied. Filtering by hierarchy dimension is not supported.</p>
             */
            public Builder subTypes(java.util.List<String> subTypes) {
                this.subTypes = subTypes;
                return this;
            }

            /**
             * <p>Optional. Set to DIM to query dimension tables, or FACT to query fact tables. If omitted, both types of tables are returned. Pass enum names in uppercase.</p>
             * 
             * <strong>example:</strong>
             * <p>DIM</p>
             */
            public Builder tableType(String tableType) {
                this.tableType = tableType;
                return this;
            }

            public ListLogicalTablesRequestQuery build() {
                return new ListLogicalTablesRequestQuery(this);
            } 

        } 

    }
}
