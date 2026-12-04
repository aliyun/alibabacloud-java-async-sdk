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
 * {@link ListTenantObjectBindingsByAsyncRequest} extends {@link RequestModel}
 *
 * <p>ListTenantObjectBindingsByAsyncRequest</p>
 */
public class ListTenantObjectBindingsByAsyncRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("key")
    @com.aliyun.core.annotation.Validation(required = true)
    private String key;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("marker")
    private String marker;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxItem")
    private Integer maxItem;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    private ListTenantObjectBindingsByAsyncRequest(Builder builder) {
        super(builder);
        this.key = builder.key;
        this.marker = builder.marker;
        this.maxItem = builder.maxItem;
        this.name = builder.name;
        this.regionId = builder.regionId;
        this.tenantId = builder.tenantId;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListTenantObjectBindingsByAsyncRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return key
     */
    public String getKey() {
        return this.key;
    }

    /**
     * @return marker
     */
    public String getMarker() {
        return this.marker;
    }

    /**
     * @return maxItem
     */
    public Integer getMaxItem() {
        return this.maxItem;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<ListTenantObjectBindingsByAsyncRequest, Builder> {
        private String key; 
        private String marker; 
        private Integer maxItem; 
        private String name; 
        private String regionId; 
        private String tenantId; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(ListTenantObjectBindingsByAsyncRequest request) {
            super(request);
            this.key = request.key;
            this.marker = request.marker;
            this.maxItem = request.maxItem;
            this.name = request.name;
            this.regionId = request.regionId;
            this.tenantId = request.tenantId;
            this.type = request.type;
        } 

        /**
         * <p>The query dimension. A value of project indicates that resources bound to a specified project are queried. A value of tenant indicates that projects bound to a specified resource are queried.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>tenant</p>
         */
        public Builder key(String key) {
            this.putQueryParameter("key", key);
            this.key = key;
            return this;
        }

        /**
         * <p>The pagination cursor. This parameter can be omitted for the first query. To query the next page, pass the marker returned from the previous page.</p>
         * 
         * <strong>example:</strong>
         * <p>next-page-token</p>
         */
        public Builder marker(String marker) {
            this.putQueryParameter("marker", marker);
            this.marker = marker;
            return this;
        }

        /**
         * <p>The maximum number of records to query per page. Default value: 10. If a value greater than 10 is specified, it is processed as 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxItem(Integer maxItem) {
            this.putQueryParameter("maxItem", maxItem);
            this.maxItem = maxItem;
            return this;
        }

        /**
         * <p>The name of the bound object. If key is project, specify the project name. If key is tenant, specify the tenant resource name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_quota</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The MaxCompute region ID where the resource resides. If omitted, the region in the call context is used.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The MaxCompute tenant ID. If omitted, the tenant in the call context is used.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        /**
         * <p>The type of the resource to attach. Common valid values include QUOTA (quota), NETWORKLINK (network connectivity), SERVER (external data source), and IMAGE (image).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>QUOTA</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("type", type);
            this.type = type;
            return this;
        }

        @Override
        public ListTenantObjectBindingsByAsyncRequest build() {
            return new ListTenantObjectBindingsByAsyncRequest(this);
        } 

    } 

}
