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
 * {@link ListSummaryTablesRequest} extends {@link RequestModel}
 *
 * <p>ListSummaryTablesRequest</p>
 */
public class ListSummaryTablesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizUnitId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long bizUnitId;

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

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Query")
    private ListSummaryTablesRequestQuery query;

    private ListSummaryTablesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizUnitId = builder.bizUnitId;
        this.env = builder.env;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.query = builder.query;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSummaryTablesRequest create() {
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
     * @return bizUnitId
     */
    public Long getBizUnitId() {
        return this.bizUnitId;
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
     * @return query
     */
    public ListSummaryTablesRequestQuery getQuery() {
        return this.query;
    }

    public static final class Builder extends Request.Builder<ListSummaryTablesRequest, Builder> {
        private String regionId; 
        private Long bizUnitId; 
        private String env; 
        private Long opTenantId; 
        private String opUserId; 
        private ListSummaryTablesRequestQuery query; 

        private Builder() {
            super();
        } 

        private Builder(ListSummaryTablesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizUnitId = request.bizUnitId;
            this.env = request.env;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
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
         * <p>Required. The business unit ID. Only aggregate tables in visible projects under this unit in the current environment are returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        public Builder bizUnitId(Long bizUnitId) {
            this.putQueryParameter("BizUnitId", bizUnitId);
            this.bizUnitId = bizUnitId;
            return this;
        }

        /**
         * <p>Optional. Default value: PROD. The basic mode uses only PROD (production environment). The standard mode supports DEV (development environment) or PROD (production environment). List and detail queries use the same environment.</p>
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
         * <p>The ID of the operator.</p>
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
         * <p>Optional. Pass pagination and filter conditions as a JSON object. If omitted, the first page with 20 entries per page is queried. Example: {&quot;PeriodTypes&quot;:[&quot;DAY&quot;],&quot;Page&quot;:1,&quot;PageSize&quot;:20}.</p>
         */
        public Builder query(ListSummaryTablesRequestQuery query) {
            String queryShrink = shrink(query, "Query", "json");
            this.putBodyParameter("Query", queryShrink);
            this.query = query;
            return this;
        }

        @Override
        public ListSummaryTablesRequest build() {
            return new ListSummaryTablesRequest(this);
        } 

    } 

    /**
     * 
     * {@link ListSummaryTablesRequest} extends {@link TeaModel}
     *
     * <p>ListSummaryTablesRequest</p>
     */
    public static class ListSummaryTablesRequestQuery extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Keyword")
        private String keyword;

        @com.aliyun.core.annotation.NameInMap("Page")
        private Integer page;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("PeriodTypes")
        private java.util.List<String> periodTypes;

        private ListSummaryTablesRequestQuery(Builder builder) {
            this.keyword = builder.keyword;
            this.page = builder.page;
            this.pageSize = builder.pageSize;
            this.periodTypes = builder.periodTypes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ListSummaryTablesRequestQuery create() {
            return builder().build();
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

        public static final class Builder {
            private String keyword; 
            private Integer page; 
            private Integer pageSize; 
            private java.util.List<String> periodTypes; 

            private Builder() {
            } 

            private Builder(ListSummaryTablesRequestQuery model) {
                this.keyword = model.keyword;
                this.page = model.page;
                this.pageSize = model.pageSize;
                this.periodTypes = model.periodTypes;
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
             * <p>Optional. The page number starts from 1. Default value: 1. Increment Page by 1 for each subsequent page while keeping other filter conditions unchanged.</p>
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
             * <p>Optional. Pass an array of time granularity strings. Valid values: DAY (day), HOUR (hour), and MINUTE (minute). Example: [&quot;DAY&quot;,&quot;HOUR&quot;]. If omitted or an empty array [] is passed, no time granularity filtering is applied.</p>
             */
            public Builder periodTypes(java.util.List<String> periodTypes) {
                this.periodTypes = periodTypes;
                return this;
            }

            public ListSummaryTablesRequestQuery build() {
                return new ListSummaryTablesRequestQuery(this);
            } 

        } 

    }
}
