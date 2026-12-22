// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ehpcinstant20230701.models;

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
 * {@link ListFirewallPoliciesRequest} extends {@link RequestModel}
 *
 * <p>ListFirewallPoliciesRequest</p>
 */
public class ListFirewallPoliciesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Filter")
    private Filter filter;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    private ListFirewallPoliciesRequest(Builder builder) {
        super(builder);
        this.filter = builder.filter;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListFirewallPoliciesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return filter
     */
    public Filter getFilter() {
        return this.filter;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    public static final class Builder extends Request.Builder<ListFirewallPoliciesRequest, Builder> {
        private Filter filter; 
        private Integer pageNumber; 
        private Integer pageSize; 

        private Builder() {
            super();
        } 

        private Builder(ListFirewallPoliciesRequest request) {
            super(request);
            this.filter = request.filter;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
        } 

        /**
         * <p>The filter conditions for the query.</p>
         */
        public Builder filter(Filter filter) {
            String filterShrink = shrink(filter, "Filter", "json");
            this.putQueryParameter("Filter", filterShrink);
            this.filter = filter;
            return this;
        }

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries to return on each page for a paging query. Valid values: 1 to 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        @Override
        public ListFirewallPoliciesRequest build() {
            return new ListFirewallPoliciesRequest(this);
        } 

    } 

    /**
     * 
     * {@link ListFirewallPoliciesRequest} extends {@link TeaModel}
     *
     * <p>ListFirewallPoliciesRequest</p>
     */
    public static class Filter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FirewallPolicyId")
        private String firewallPolicyId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private Filter(Builder builder) {
            this.firewallPolicyId = builder.firewallPolicyId;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Filter create() {
            return builder().build();
        }

        /**
         * @return firewallPolicyId
         */
        public String getFirewallPolicyId() {
            return this.firewallPolicyId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String firewallPolicyId; 
            private String name; 

            private Builder() {
            } 

            private Builder(Filter model) {
                this.firewallPolicyId = model.firewallPolicyId;
                this.name = model.name;
            } 

            /**
             * <p>The ID of the firewall policy.</p>
             * 
             * <strong>example:</strong>
             * <p>fw-xxx</p>
             */
            public Builder firewallPolicyId(String firewallPolicyId) {
                this.firewallPolicyId = firewallPolicyId;
                return this;
            }

            /**
             * <p>The name of the firewall.</p>
             * 
             * <strong>example:</strong>
             * <p>firewall1</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Filter build() {
                return new Filter(this);
            } 

        } 

    }
}
