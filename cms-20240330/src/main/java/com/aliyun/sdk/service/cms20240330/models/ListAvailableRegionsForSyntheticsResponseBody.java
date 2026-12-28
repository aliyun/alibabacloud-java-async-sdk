// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ListAvailableRegionsForSyntheticsResponseBody} extends {@link TeaModel}
 *
 * <p>ListAvailableRegionsForSyntheticsResponseBody</p>
 */
public class ListAvailableRegionsForSyntheticsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("regions")
    private java.util.List<String> regions;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListAvailableRegionsForSyntheticsResponseBody(Builder builder) {
        this.regions = builder.regions;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAvailableRegionsForSyntheticsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regions
     */
    public java.util.List<String> getRegions() {
        return this.regions;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<String> regions; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListAvailableRegionsForSyntheticsResponseBody model) {
            this.regions = model.regions;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of regions supported by synthetic monitoring. If <code>relatedService</code> is specified, the regions supported by both synthetic monitoring and all specified services are returned. The list may be empty.</p>
         */
        public Builder regions(java.util.List<String> regions) {
            this.regions = regions;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>72D1A6B4-9F73-4DE8-8B5C-F4C12A0E998D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListAvailableRegionsForSyntheticsResponseBody build() {
            return new ListAvailableRegionsForSyntheticsResponseBody(this);
        } 

    } 

}
