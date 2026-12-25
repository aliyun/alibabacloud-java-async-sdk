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
 * {@link ListAtomicIndexRequest} extends {@link RequestModel}
 *
 * <p>ListAtomicIndexRequest</p>
 */
public class ListAtomicIndexRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AtomicIndexFilterCriteria")
    private AtomicIndexFilterCriteria atomicIndexFilterCriteria;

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
    @com.aliyun.core.annotation.NameInMap("PaginationCriteria")
    private PaginationCriteria paginationCriteria;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    private Long projectId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SearchCriteria")
    private SearchCriteria searchCriteria;

    private ListAtomicIndexRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.atomicIndexFilterCriteria = builder.atomicIndexFilterCriteria;
        this.bizUnitId = builder.bizUnitId;
        this.env = builder.env;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.paginationCriteria = builder.paginationCriteria;
        this.projectId = builder.projectId;
        this.searchCriteria = builder.searchCriteria;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAtomicIndexRequest create() {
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
     * @return atomicIndexFilterCriteria
     */
    public AtomicIndexFilterCriteria getAtomicIndexFilterCriteria() {
        return this.atomicIndexFilterCriteria;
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
     * @return paginationCriteria
     */
    public PaginationCriteria getPaginationCriteria() {
        return this.paginationCriteria;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    /**
     * @return searchCriteria
     */
    public SearchCriteria getSearchCriteria() {
        return this.searchCriteria;
    }

    public static final class Builder extends Request.Builder<ListAtomicIndexRequest, Builder> {
        private String regionId; 
        private AtomicIndexFilterCriteria atomicIndexFilterCriteria; 
        private Long bizUnitId; 
        private String env; 
        private Long opTenantId; 
        private String opUserId; 
        private PaginationCriteria paginationCriteria; 
        private Long projectId; 
        private SearchCriteria searchCriteria; 

        private Builder() {
            super();
        } 

        private Builder(ListAtomicIndexRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.atomicIndexFilterCriteria = request.atomicIndexFilterCriteria;
            this.bizUnitId = request.bizUnitId;
            this.env = request.env;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
            this.paginationCriteria = request.paginationCriteria;
            this.projectId = request.projectId;
            this.searchCriteria = request.searchCriteria;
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
         * <p>Optional. A JSON object that specifies the atomic metric type, business entity, and development status. Specify only the fields that you want to filter by.</p>
         */
        public Builder atomicIndexFilterCriteria(AtomicIndexFilterCriteria atomicIndexFilterCriteria) {
            String atomicIndexFilterCriteriaShrink = shrink(atomicIndexFilterCriteria, "AtomicIndexFilterCriteria", "json");
            this.putBodyParameter("AtomicIndexFilterCriteria", atomicIndexFilterCriteriaShrink);
            this.atomicIndexFilterCriteria = atomicIndexFilterCriteria;
            return this;
        }

        /**
         * <p>Required. The business unit to query. If ProjectId is also specified, the project must belong to this business unit.</p>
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
         * <p>For dual-environment projects, set this parameter to DEV to query the development environment or PROD to query the production environment. For basic projects, only PROD is supported. If omitted, the default value is PROD.</p>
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
         * <p>Optional. A JSON object. To query by page, use Page and PageSize. To query by offset, use Offset and PageSize. By default, 10 records are retrieved starting from the first record.</p>
         */
        public Builder paginationCriteria(PaginationCriteria paginationCriteria) {
            String paginationCriteriaShrink = shrink(paginationCriteria, "PaginationCriteria", "json");
            this.putBodyParameter("PaginationCriteria", paginationCriteriaShrink);
            this.paginationCriteria = paginationCriteria;
            return this;
        }

        /**
         * <p>Optional. If specified, the project must belong to the business unit specified by BizUnitId and you must have view permissions. If omitted, only the projects that the current user can view within the business unit are queried.</p>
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
         * <p>Optional. A JSON object that provides name keywords or a range of owners. If both are specified, the query matches by name or owner.</p>
         */
        public Builder searchCriteria(SearchCriteria searchCriteria) {
            String searchCriteriaShrink = shrink(searchCriteria, "SearchCriteria", "json");
            this.putBodyParameter("SearchCriteria", searchCriteriaShrink);
            this.searchCriteria = searchCriteria;
            return this;
        }

        @Override
        public ListAtomicIndexRequest build() {
            return new ListAtomicIndexRequest(this);
        } 

    } 

    /**
     * 
     * {@link ListAtomicIndexRequest} extends {@link TeaModel}
     *
     * <p>ListAtomicIndexRequest</p>
     */
    public static class AtomicIndexFilterCriteria extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AtomIndexType")
        private String atomIndexType;

        @com.aliyun.core.annotation.NameInMap("BizEntityIdList")
        private java.util.List<String> bizEntityIdList;

        @com.aliyun.core.annotation.NameInMap("StatusList")
        private java.util.List<String> statusList;

        private AtomicIndexFilterCriteria(Builder builder) {
            this.atomIndexType = builder.atomIndexType;
            this.bizEntityIdList = builder.bizEntityIdList;
            this.statusList = builder.statusList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AtomicIndexFilterCriteria create() {
            return builder().build();
        }

        /**
         * @return atomIndexType
         */
        public String getAtomIndexType() {
            return this.atomIndexType;
        }

        /**
         * @return bizEntityIdList
         */
        public java.util.List<String> getBizEntityIdList() {
            return this.bizEntityIdList;
        }

        /**
         * @return statusList
         */
        public java.util.List<String> getStatusList() {
            return this.statusList;
        }

        public static final class Builder {
            private String atomIndexType; 
            private java.util.List<String> bizEntityIdList; 
            private java.util.List<String> statusList; 

            private Builder() {
            } 

            private Builder(AtomicIndexFilterCriteria model) {
                this.atomIndexType = model.atomIndexType;
                this.bizEntityIdList = model.bizEntityIdList;
                this.statusList = model.statusList;
            } 

            /**
             * <p>Set this parameter to the string &quot;0&quot; to filter regular atomic metrics, or &quot;1&quot; to filter derived atomic metrics. If omitted, all types are queried. The return values are PROTO and DERIVED, respectively.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder atomIndexType(String atomIndexType) {
                this.atomIndexType = atomIndexType;
                return this;
            }

            /**
             * <p>An array of strings that represent business entity IDs. Use the ID of a business object or business activity. Specify one entity at a time, such as [&quot;223386&quot;].</p>
             */
            public Builder bizEntityIdList(java.util.List<String> bizEntityIdList) {
                this.bizEntityIdList = bizEntityIdList;
                return this;
            }

            /**
             * <p>An array of strings that represent development status codes. Valid values: &quot;0&quot; for Draft, &quot;1&quot; for Submitting, &quot;2&quot; for Submitted, and &quot;100&quot; for Developing. For example, set this parameter to [&quot;0&quot;,&quot;100&quot;] to find working versions that are pending submission.</p>
             */
            public Builder statusList(java.util.List<String> statusList) {
                this.statusList = statusList;
                return this;
            }

            public AtomicIndexFilterCriteria build() {
                return new AtomicIndexFilterCriteria(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAtomicIndexRequest} extends {@link TeaModel}
     *
     * <p>ListAtomicIndexRequest</p>
     */
    public static class PaginationCriteria extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DoNotCount")
        private Boolean doNotCount;

        @com.aliyun.core.annotation.NameInMap("Offset")
        private Integer offset;

        @com.aliyun.core.annotation.NameInMap("Page")
        private Integer page;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        private PaginationCriteria(Builder builder) {
            this.doNotCount = builder.doNotCount;
            this.offset = builder.offset;
            this.page = builder.page;
            this.pageSize = builder.pageSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PaginationCriteria create() {
            return builder().build();
        }

        /**
         * @return doNotCount
         */
        public Boolean getDoNotCount() {
            return this.doNotCount;
        }

        /**
         * @return offset
         */
        public Integer getOffset() {
            return this.offset;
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

        public static final class Builder {
            private Boolean doNotCount; 
            private Integer offset; 
            private Integer page; 
            private Integer pageSize; 

            private Builder() {
            } 

            private Builder(PaginationCriteria model) {
                this.doNotCount = model.doNotCount;
                this.offset = model.offset;
                this.page = model.page;
                this.pageSize = model.pageSize;
            } 

            /**
             * <p>Specifies whether to skip counting the total number of records. If omitted or set to false, the total count is queried. Set this parameter to true to reduce counting overhead. When paginating, the pagination ends when the number of returned records is less than PageSize.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder doNotCount(Boolean doNotCount) {
                this.doNotCount = doNotCount;
                return this;
            }

            /**
             * <p>Starts counting from 0. If a non-negative value is passed, it takes precedence over Page. Omit this parameter when querying by page number.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder offset(Integer offset) {
                this.offset = offset;
                return this;
            }

            /**
             * <p>Starts from 1. When paginating by page number, specify a positive PageSize and omit Offset. If neither the page number nor the offset is specified, the query starts from the first record.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder page(Integer page) {
                this.page = page;
                return this;
            }

            /**
             * <p>The maximum number of records to read at a time. If omitted or set to a value less than or equal to 0, the default value 10 is used.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            public PaginationCriteria build() {
                return new PaginationCriteria(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAtomicIndexRequest} extends {@link TeaModel}
     *
     * <p>ListAtomicIndexRequest</p>
     */
    public static class SearchCriteria extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Keyword")
        private String keyword;

        @com.aliyun.core.annotation.NameInMap("OwnerIdList")
        private java.util.List<String> ownerIdList;

        private SearchCriteria(Builder builder) {
            this.keyword = builder.keyword;
            this.ownerIdList = builder.ownerIdList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SearchCriteria create() {
            return builder().build();
        }

        /**
         * @return keyword
         */
        public String getKeyword() {
            return this.keyword;
        }

        /**
         * @return ownerIdList
         */
        public java.util.List<String> getOwnerIdList() {
            return this.ownerIdList;
        }

        public static final class Builder {
            private String keyword; 
            private java.util.List<String> ownerIdList; 

            private Builder() {
            } 

            private Builder(SearchCriteria model) {
                this.keyword = model.keyword;
                this.ownerIdList = model.ownerIdList;
            } 

            /**
             * <p>Performs a fuzzy search by English or Chinese name. If omitted, no name filter is applied.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0a</p>
             */
            public Builder keyword(String keyword) {
                this.keyword = keyword;
                return this;
            }

            /**
             * <p>An array of strings that represent owner user IDs. Used to match by owner. Pass user IDs instead of display names.</p>
             */
            public Builder ownerIdList(java.util.List<String> ownerIdList) {
                this.ownerIdList = ownerIdList;
                return this;
            }

            public SearchCriteria build() {
                return new SearchCriteria(this);
            } 

        } 

    }
}
