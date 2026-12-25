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
 * {@link ListDerivedIndexRequest} extends {@link RequestModel}
 *
 * <p>ListDerivedIndexRequest</p>
 */
public class ListDerivedIndexRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizUnitId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long bizUnitId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DerivedIndexFilterCriteria")
    private DerivedIndexFilterCriteria derivedIndexFilterCriteria;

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

    private ListDerivedIndexRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizUnitId = builder.bizUnitId;
        this.derivedIndexFilterCriteria = builder.derivedIndexFilterCriteria;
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

    public static ListDerivedIndexRequest create() {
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
     * @return derivedIndexFilterCriteria
     */
    public DerivedIndexFilterCriteria getDerivedIndexFilterCriteria() {
        return this.derivedIndexFilterCriteria;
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

    public static final class Builder extends Request.Builder<ListDerivedIndexRequest, Builder> {
        private String regionId; 
        private Long bizUnitId; 
        private DerivedIndexFilterCriteria derivedIndexFilterCriteria; 
        private String env; 
        private Long opTenantId; 
        private String opUserId; 
        private PaginationCriteria paginationCriteria; 
        private Long projectId; 
        private SearchCriteria searchCriteria; 

        private Builder() {
            super();
        } 

        private Builder(ListDerivedIndexRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizUnitId = request.bizUnitId;
            this.derivedIndexFilterCriteria = request.derivedIndexFilterCriteria;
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
         * <p>Required. The ID of the business unit to query. If ProjectId is also specified, the project must belong to this business unit.</p>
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
         * <p>Optional. A JSON object used to filter derived metrics by parent atomic metric, business condition, statistical granularity, and other attributes. Each sub-item is an array of strings. Numeric IDs must also be enclosed in double quotation marks. We recommend that you omit SummaryIds for now.</p>
         */
        public Builder derivedIndexFilterCriteria(DerivedIndexFilterCriteria derivedIndexFilterCriteria) {
            String derivedIndexFilterCriteriaShrink = shrink(derivedIndexFilterCriteria, "DerivedIndexFilterCriteria", "json");
            this.putBodyParameter("DerivedIndexFilterCriteria", derivedIndexFilterCriteriaShrink);
            this.derivedIndexFilterCriteria = derivedIndexFilterCriteria;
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
         * <p>Optional. A JSON object. To query by page, use Page and PageSize. To query by offset, use Offset and PageSize. By default, 10 records are retrieved starting from the first record.</p>
         */
        public Builder paginationCriteria(PaginationCriteria paginationCriteria) {
            String paginationCriteriaShrink = shrink(paginationCriteria, "PaginationCriteria", "json");
            this.putBodyParameter("PaginationCriteria", paginationCriteriaShrink);
            this.paginationCriteria = paginationCriteria;
            return this;
        }

        /**
         * <p>Optional. If specified, the project must belong to the business unit specified by BizUnitId and you must have view permissions on the project. If omitted, only projects in the business unit that the current user can view are queried.</p>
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
         * <p>Optional. A JSON object used to perform fuzzy search on names by using the Keyword field. To filter by owner, use DerivedIndexFilterCriteria.Creator.</p>
         */
        public Builder searchCriteria(SearchCriteria searchCriteria) {
            String searchCriteriaShrink = shrink(searchCriteria, "SearchCriteria", "json");
            this.putBodyParameter("SearchCriteria", searchCriteriaShrink);
            this.searchCriteria = searchCriteria;
            return this;
        }

        @Override
        public ListDerivedIndexRequest build() {
            return new ListDerivedIndexRequest(this);
        } 

    } 

    /**
     * 
     * {@link ListDerivedIndexRequest} extends {@link TeaModel}
     *
     * <p>ListDerivedIndexRequest</p>
     */
    public static class DerivedIndexFilterCriteria extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AtomicIndexId")
        private java.util.List<String> atomicIndexId;

        @com.aliyun.core.annotation.NameInMap("BizConditionId")
        private java.util.List<String> bizConditionId;

        @com.aliyun.core.annotation.NameInMap("BizOwnerId")
        private java.util.List<String> bizOwnerId;

        @com.aliyun.core.annotation.NameInMap("ComputeType")
        private java.util.List<String> computeType;

        @com.aliyun.core.annotation.NameInMap("Creator")
        private java.util.List<String> creator;

        @com.aliyun.core.annotation.NameInMap("GranularityId")
        private java.util.List<String> granularityId;

        @com.aliyun.core.annotation.NameInMap("IndexCatalog")
        private java.util.List<String> indexCatalog;

        @com.aliyun.core.annotation.NameInMap("PeriodType")
        private java.util.List<String> periodType;

        @com.aliyun.core.annotation.NameInMap("StatPeriod")
        private java.util.List<String> statPeriod;

        @com.aliyun.core.annotation.NameInMap("StatusList")
        private java.util.List<String> statusList;

        @com.aliyun.core.annotation.NameInMap("SummaryIds")
        private java.util.List<String> summaryIds;

        @com.aliyun.core.annotation.NameInMap("ThemeDomainId")
        private java.util.List<String> themeDomainId;

        private DerivedIndexFilterCriteria(Builder builder) {
            this.atomicIndexId = builder.atomicIndexId;
            this.bizConditionId = builder.bizConditionId;
            this.bizOwnerId = builder.bizOwnerId;
            this.computeType = builder.computeType;
            this.creator = builder.creator;
            this.granularityId = builder.granularityId;
            this.indexCatalog = builder.indexCatalog;
            this.periodType = builder.periodType;
            this.statPeriod = builder.statPeriod;
            this.statusList = builder.statusList;
            this.summaryIds = builder.summaryIds;
            this.themeDomainId = builder.themeDomainId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DerivedIndexFilterCriteria create() {
            return builder().build();
        }

        /**
         * @return atomicIndexId
         */
        public java.util.List<String> getAtomicIndexId() {
            return this.atomicIndexId;
        }

        /**
         * @return bizConditionId
         */
        public java.util.List<String> getBizConditionId() {
            return this.bizConditionId;
        }

        /**
         * @return bizOwnerId
         */
        public java.util.List<String> getBizOwnerId() {
            return this.bizOwnerId;
        }

        /**
         * @return computeType
         */
        public java.util.List<String> getComputeType() {
            return this.computeType;
        }

        /**
         * @return creator
         */
        public java.util.List<String> getCreator() {
            return this.creator;
        }

        /**
         * @return granularityId
         */
        public java.util.List<String> getGranularityId() {
            return this.granularityId;
        }

        /**
         * @return indexCatalog
         */
        public java.util.List<String> getIndexCatalog() {
            return this.indexCatalog;
        }

        /**
         * @return periodType
         */
        public java.util.List<String> getPeriodType() {
            return this.periodType;
        }

        /**
         * @return statPeriod
         */
        public java.util.List<String> getStatPeriod() {
            return this.statPeriod;
        }

        /**
         * @return statusList
         */
        public java.util.List<String> getStatusList() {
            return this.statusList;
        }

        /**
         * @return summaryIds
         */
        public java.util.List<String> getSummaryIds() {
            return this.summaryIds;
        }

        /**
         * @return themeDomainId
         */
        public java.util.List<String> getThemeDomainId() {
            return this.themeDomainId;
        }

        public static final class Builder {
            private java.util.List<String> atomicIndexId; 
            private java.util.List<String> bizConditionId; 
            private java.util.List<String> bizOwnerId; 
            private java.util.List<String> computeType; 
            private java.util.List<String> creator; 
            private java.util.List<String> granularityId; 
            private java.util.List<String> indexCatalog; 
            private java.util.List<String> periodType; 
            private java.util.List<String> statPeriod; 
            private java.util.List<String> statusList; 
            private java.util.List<String> summaryIds; 
            private java.util.List<String> themeDomainId; 

            private Builder() {
            } 

            private Builder(DerivedIndexFilterCriteria model) {
                this.atomicIndexId = model.atomicIndexId;
                this.bizConditionId = model.bizConditionId;
                this.bizOwnerId = model.bizOwnerId;
                this.computeType = model.computeType;
                this.creator = model.creator;
                this.granularityId = model.granularityId;
                this.indexCatalog = model.indexCatalog;
                this.periodType = model.periodType;
                this.statPeriod = model.statPeriod;
                this.statusList = model.statusList;
                this.summaryIds = model.summaryIds;
                this.themeDomainId = model.themeDomainId;
            } 

            /**
             * <p>An array of strings representing the IDs of parent atomic metrics. You can obtain the IDs from the Id field of the objects returned by ListAtomicIndex. Example: [&quot;223528&quot;].</p>
             */
            public Builder atomicIndexId(java.util.List<String> atomicIndexId) {
                this.atomicIndexId = atomicIndexId;
                return this;
            }

            /**
             * <p>An array of strings representing the IDs of directly associated business conditions. You can obtain the IDs from the Id field of the objects returned by ListBizCondition. This parameter does not expand the sub-conditions of combined conditions.</p>
             */
            public Builder bizConditionId(java.util.List<String> bizConditionId) {
                this.bizConditionId = bizConditionId;
                return this;
            }

            /**
             * <p>An array of strings representing the user IDs of business owners. This is different from the owner specified by Creator.</p>
             */
            public Builder bizOwnerId(java.util.List<String> bizOwnerId) {
                this.bizOwnerId = bizOwnerId;
                return this;
            }

            /**
             * <p>An array of strings representing the computing methods. Valid values: &quot;1&quot; for automatic coding, &quot;2&quot; for expert coding, &quot;3&quot; for external table registration, and &quot;4&quot; for derived metric specific. This parameter is used to filter existing records.</p>
             */
            public Builder computeType(java.util.List<String> computeType) {
                this.computeType = computeType;
                return this;
            }

            /**
             * <p>An array of strings representing the user IDs of owners. The system actually matches the current owner. After the owner is changed, the owner may be different from the creator.</p>
             */
            public Builder creator(java.util.List<String> creator) {
                this.creator = creator;
                return this;
            }

            /**
             * <p>An array of strings representing the IDs of statistical granularities. Example: [&quot;223551&quot;]. Specify the identifier of the granularity itself, not the dimension ID within the granularity.</p>
             */
            public Builder granularityId(java.util.List<String> granularityId) {
                this.granularityId = granularityId;
                return this;
            }

            /**
             * <p>An array of strings representing the IDs of metric catalogs. Obtain the Id field from CatalogDTOS in the list result and convert it to a string.</p>
             */
            public Builder indexCatalog(java.util.List<String> indexCatalog) {
                this.indexCatalog = indexCatalog;
                return this;
            }

            /**
             * <p>An array of strings representing the types of computing periods. Valid values: &quot;1&quot; for day, &quot;2&quot; for hour, and &quot;3&quot; for minute. For example, [&quot;1&quot;] indicates a daily period. Use StatPeriod to filter by statistical window.</p>
             */
            public Builder periodType(java.util.List<String> periodType) {
                this.periodType = periodType;
                return this;
            }

            /**
             * <p>An array of strings representing the IDs of statistical periods. You can obtain the IDs from the StatPeriodId field returned by ListStatPeriods. Example: [&quot;120023&quot;]. Do not pass values like 1d directly.</p>
             */
            public Builder statPeriod(java.util.List<String> statPeriod) {
                this.statPeriod = statPeriod;
                return this;
            }

            /**
             * <p>An array of strings representing the codes of development statuses. Valid values: &quot;0&quot; for draft, &quot;1&quot; for submitting, &quot;2&quot; for submitted, and &quot;100&quot; for developing. For example, [&quot;0&quot;,&quot;100&quot;] is used to find working versions to be submitted.</p>
             */
            public Builder statusList(java.util.List<String> statusList) {
                this.statusList = statusList;
                return this;
            }

            /**
             * <p>An array of strings representing the IDs of aggregate tables. The current implementation may misread IndexCatalog. Passing this parameter alone may cause an error, so we recommend that you omit it. To filter by the aggregate table of a business unit, you can check the UnitSummaryId field in the results page by page.</p>
             */
            public Builder summaryIds(java.util.List<String> summaryIds) {
                this.summaryIds = summaryIds;
                return this;
            }

            /**
             * <p>An array of strings representing the IDs of data domains. This corresponds to DataDomainId. You cannot use the business unit ID.</p>
             */
            public Builder themeDomainId(java.util.List<String> themeDomainId) {
                this.themeDomainId = themeDomainId;
                return this;
            }

            public DerivedIndexFilterCriteria build() {
                return new DerivedIndexFilterCriteria(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDerivedIndexRequest} extends {@link TeaModel}
     *
     * <p>ListDerivedIndexRequest</p>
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
             * <p>If omitted or set to false, the total count is queried. Set this parameter to true to reduce the counting overhead. When paging, the pagination ends when the number of returned records is less than PageSize.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder doNotCount(Boolean doNotCount) {
                this.doNotCount = doNotCount;
                return this;
            }

            /**
             * <p>The offset starts from 0. If a non-negative value is passed, it takes precedence over Page. Omit this parameter when querying by page number.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder offset(Integer offset) {
                this.offset = offset;
                return this;
            }

            /**
             * <p>The page number starts from 1. When paging by page number, specify a positive PageSize and omit Offset. If neither the page number nor the offset is specified, the query starts from the first record.</p>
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
     * {@link ListDerivedIndexRequest} extends {@link TeaModel}
     *
     * <p>ListDerivedIndexRequest</p>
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
             * <p>Performs a fuzzy search by English or Chinese name. If omitted, no restriction is applied to the name.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0a</p>
             */
            public Builder keyword(String keyword) {
                this.keyword = keyword;
                return this;
            }

            /**
             * <p>This field is not used for the current derived metric name search. We recommend that you omit it. To query by owner, pass DerivedIndexFilterCriteria.Creator.</p>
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
