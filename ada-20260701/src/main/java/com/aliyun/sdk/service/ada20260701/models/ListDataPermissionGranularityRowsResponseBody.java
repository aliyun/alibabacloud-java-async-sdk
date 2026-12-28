// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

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
 * {@link ListDataPermissionGranularityRowsResponseBody} extends {@link TeaModel}
 *
 * <p>ListDataPermissionGranularityRowsResponseBody</p>
 */
public class ListDataPermissionGranularityRowsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("GranularityId")
    private String granularityId;

    @com.aliyun.core.annotation.NameInMap("ManagedTableName")
    private String managedTableName;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Rows")
    private java.util.List<Rows> rows;

    @com.aliyun.core.annotation.NameInMap("Slots")
    private java.util.List<Slots> slots;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListDataPermissionGranularityRowsResponseBody(Builder builder) {
        this.granularityId = builder.granularityId;
        this.managedTableName = builder.managedTableName;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.rows = builder.rows;
        this.slots = builder.slots;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDataPermissionGranularityRowsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return granularityId
     */
    public String getGranularityId() {
        return this.granularityId;
    }

    /**
     * @return managedTableName
     */
    public String getManagedTableName() {
        return this.managedTableName;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return rows
     */
    public java.util.List<Rows> getRows() {
        return this.rows;
    }

    /**
     * @return slots
     */
    public java.util.List<Slots> getSlots() {
        return this.slots;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String granularityId; 
        private String managedTableName; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private java.util.List<Rows> rows; 
        private java.util.List<Slots> slots; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListDataPermissionGranularityRowsResponseBody model) {
            this.granularityId = model.granularityId;
            this.managedTableName = model.managedTableName;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.rows = model.rows;
            this.slots = model.slots;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The unique identifier of the permission granularity corresponding to the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>dpgran_01j8example001</p>
         */
        public Builder granularityId(String granularityId) {
            this.granularityId = granularityId;
            return this;
        }

        /**
         * <p>The full name of the managed authorization table in the current database.</p>
         * 
         * <strong>example:</strong>
         * <p>ada_security.perm_dpgran_01j8example001</p>
         */
        public Builder managedTableName(String managedTableName) {
            this.managedTableName = managedTableName;
            return this;
        }

        /**
         * <p>The actual number of entries per page used in the current paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The opaque token used to query the next page. An empty string indicates the last page.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJvZmZzZXQiOjIwfQ</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which is used to associate the request with server logs.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Each item includes customer_user_id, matched_principals, dimensions, remark, last_request_id, and updated_at_ms.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;CustomerUserId&quot;:&quot;emp_001&quot;,&quot;MatchedPrincipals&quot;:[{&quot;PrincipalType&quot;:&quot;User&quot;,&quot;PrincipalId&quot;:&quot;ada-1000000000000001&quot;,&quot;DisplayName&quot;:&quot;张三&quot;}],&quot;Dimensions&quot;:{&quot;region_code&quot;:&quot;华东&quot;,&quot;brand_id&quot;:1001},&quot;Remark&quot;:&quot;华东大区门店授权&quot;,&quot;LastRequestId&quot;:&quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;,&quot;UpdatedAtMs&quot;:1788332400000}]</p>
         */
        public Builder rows(java.util.List<Rows> rows) {
            this.rows = rows;
            return this;
        }

        /**
         * <p>The array of permission dimension definitions for the granularity, including key, label, data_type, and allow_wildcard.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Key&quot;:&quot;region_code&quot;,&quot;Label&quot;:&quot;销售大区&quot;,&quot;DataType&quot;:&quot;text&quot;,&quot;AllowWildcard&quot;:true},{&quot;Key&quot;:&quot;brand_id&quot;,&quot;Label&quot;:&quot;品牌编号&quot;,&quot;DataType&quot;:&quot;bigint&quot;,&quot;AllowWildcard&quot;:false}]</p>
         */
        public Builder slots(java.util.List<Slots> slots) {
            this.slots = slots;
            return this;
        }

        /**
         * <p>The total number of authorization data entries that match the current filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListDataPermissionGranularityRowsResponseBody build() {
            return new ListDataPermissionGranularityRowsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListDataPermissionGranularityRowsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDataPermissionGranularityRowsResponseBody</p>
     */
    public static class MatchedPrincipals extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("PrincipalId")
        private String principalId;

        @com.aliyun.core.annotation.NameInMap("PrincipalType")
        private String principalType;

        private MatchedPrincipals(Builder builder) {
            this.displayName = builder.displayName;
            this.principalId = builder.principalId;
            this.principalType = builder.principalType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MatchedPrincipals create() {
            return builder().build();
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return principalId
         */
        public String getPrincipalId() {
            return this.principalId;
        }

        /**
         * @return principalType
         */
        public String getPrincipalType() {
            return this.principalType;
        }

        public static final class Builder {
            private String displayName; 
            private String principalId; 
            private String principalType; 

            private Builder() {
            } 

            private Builder(MatchedPrincipals model) {
                this.displayName = model.displayName;
                this.principalId = model.principalId;
                this.principalType = model.principalType;
            } 

            /**
             * <p>The display name of the member.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The stable principal_id of the member in ADA.</p>
             * 
             * <strong>example:</strong>
             * <p>ada-1000000000000001</p>
             */
            public Builder principalId(String principalId) {
                this.principalId = principalId;
                return this;
            }

            /**
             * <p>The principal type of the member. Valid values: User, RamRole.</p>
             * 
             * <strong>example:</strong>
             * <p>User</p>
             */
            public Builder principalType(String principalType) {
                this.principalType = principalType;
                return this;
            }

            public MatchedPrincipals build() {
                return new MatchedPrincipals(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDataPermissionGranularityRowsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDataPermissionGranularityRowsResponseBody</p>
     */
    public static class Rows extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CustomerUserId")
        private String customerUserId;

        @com.aliyun.core.annotation.NameInMap("Dimensions")
        private java.util.Map<String, ?> dimensions;

        @com.aliyun.core.annotation.NameInMap("LastRequestId")
        private String lastRequestId;

        @com.aliyun.core.annotation.NameInMap("MatchedPrincipals")
        private java.util.List<MatchedPrincipals> matchedPrincipals;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        @com.aliyun.core.annotation.NameInMap("UpdatedAtMs")
        private Long updatedAtMs;

        private Rows(Builder builder) {
            this.customerUserId = builder.customerUserId;
            this.dimensions = builder.dimensions;
            this.lastRequestId = builder.lastRequestId;
            this.matchedPrincipals = builder.matchedPrincipals;
            this.remark = builder.remark;
            this.updatedAtMs = builder.updatedAtMs;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Rows create() {
            return builder().build();
        }

        /**
         * @return customerUserId
         */
        public String getCustomerUserId() {
            return this.customerUserId;
        }

        /**
         * @return dimensions
         */
        public java.util.Map<String, ?> getDimensions() {
            return this.dimensions;
        }

        /**
         * @return lastRequestId
         */
        public String getLastRequestId() {
            return this.lastRequestId;
        }

        /**
         * @return matchedPrincipals
         */
        public java.util.List<MatchedPrincipals> getMatchedPrincipals() {
            return this.matchedPrincipals;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        /**
         * @return updatedAtMs
         */
        public Long getUpdatedAtMs() {
            return this.updatedAtMs;
        }

        public static final class Builder {
            private String customerUserId; 
            private java.util.Map<String, ?> dimensions; 
            private String lastRequestId; 
            private java.util.List<MatchedPrincipals> matchedPrincipals; 
            private String remark; 
            private Long updatedAtMs; 

            private Builder() {
            } 

            private Builder(Rows model) {
                this.customerUserId = model.customerUserId;
                this.dimensions = model.dimensions;
                this.lastRequestId = model.lastRequestId;
                this.matchedPrincipals = model.matchedPrincipals;
                this.remark = model.remark;
                this.updatedAtMs = model.updatedAtMs;
            } 

            /**
             * <p>The identifier of the business system user to which the authorization row belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>emp_001</p>
             */
            public Builder customerUserId(String customerUserId) {
                this.customerUserId = customerUserId;
                return this;
            }

            /**
             * <p>The dynamic key-value pairs with the dimension code as the key and the dimension authorization value (text or 64-bit integer) as the value.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;region_code&quot;:&quot;华东&quot;,&quot;brand_id&quot;:1001}</p>
             */
            public Builder dimensions(java.util.Map<String, ?> dimensions) {
                this.dimensions = dimensions;
                return this;
            }

            /**
             * <p>The request ID when the authorization row was last written.</p>
             * 
             * <strong>example:</strong>
             * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
             */
            public Builder lastRequestId(String lastRequestId) {
                this.lastRequestId = lastRequestId;
                return this;
            }

            /**
             * <p>The list of summaries of ADA members that have established identity mappings with the business system user ID.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;PrincipalType&quot;:&quot;User&quot;,&quot;PrincipalId&quot;:&quot;ada-1000000000000001&quot;,&quot;DisplayName&quot;:&quot;张三&quot;}]</p>
             */
            public Builder matchedPrincipals(java.util.List<MatchedPrincipals> matchedPrincipals) {
                this.matchedPrincipals = matchedPrincipals;
                return this;
            }

            /**
             * <p>The descriptive text used for display and search positioning, which is not involved in row-level filtering of the data table.</p>
             * 
             * <strong>example:</strong>
             * <p>Store authorization for the East China region</p>
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            /**
             * <p>The last update time of the authorization row, in the UNIX millisecond timestamp format.</p>
             * 
             * <strong>example:</strong>
             * <p>1788332400000</p>
             */
            public Builder updatedAtMs(Long updatedAtMs) {
                this.updatedAtMs = updatedAtMs;
                return this;
            }

            public Rows build() {
                return new Rows(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDataPermissionGranularityRowsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDataPermissionGranularityRowsResponseBody</p>
     */
    public static class Slots extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllowWildcard")
        private Boolean allowWildcard;

        @com.aliyun.core.annotation.NameInMap("DataType")
        private String dataType;

        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        private Slots(Builder builder) {
            this.allowWildcard = builder.allowWildcard;
            this.dataType = builder.dataType;
            this.key = builder.key;
            this.label = builder.label;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Slots create() {
            return builder().build();
        }

        /**
         * @return allowWildcard
         */
        public Boolean getAllowWildcard() {
            return this.allowWildcard;
        }

        /**
         * @return dataType
         */
        public String getDataType() {
            return this.dataType;
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        public static final class Builder {
            private Boolean allowWildcard; 
            private String dataType; 
            private String key; 
            private String label; 

            private Builder() {
            } 

            private Builder(Slots model) {
                this.allowWildcard = model.allowWildcard;
                this.dataType = model.dataType;
                this.key = model.key;
                this.label = model.label;
            } 

            /**
             * <p>Specifies whether to allow the use of * to wildcard all values. This can be enabled only for dimensions of the text type.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder allowWildcard(Boolean allowWildcard) {
                this.allowWildcard = allowWildcard;
                return this;
            }

            /**
             * <p>The data type of the dimension column. Valid values: text, bigint.</p>
             * 
             * <strong>example:</strong>
             * <p>text</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>The name of the dimension column in the managed authorization table.</p>
             * 
             * <strong>example:</strong>
             * <p>region_code</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The Chinese name of the dimension for display purposes.</p>
             * 
             * <strong>example:</strong>
             * <p>销售大区</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            public Slots build() {
                return new Slots(this);
            } 

        } 

    }
}
