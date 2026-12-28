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
 * {@link ListAvailableRegionsForSyntheticsRequest} extends {@link RequestModel}
 *
 * <p>ListAvailableRegionsForSyntheticsRequest</p>
 */
public class ListAvailableRegionsForSyntheticsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("relatedService")
    private String relatedService;

    private ListAvailableRegionsForSyntheticsRequest(Builder builder) {
        super(builder);
        this.relatedService = builder.relatedService;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAvailableRegionsForSyntheticsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return relatedService
     */
    public String getRelatedService() {
        return this.relatedService;
    }

    public static final class Builder extends Request.Builder<ListAvailableRegionsForSyntheticsRequest, Builder> {
        private String relatedService; 

        private Builder() {
            super();
        } 

        private Builder(ListAvailableRegionsForSyntheticsRequest request) {
            super(request);
            this.relatedService = request.relatedService;
        } 

        /**
         * <p>The identifier of the associated service, which is used to filter the regions available for synthetic monitoring. Separate multiple identifiers with commas (<code>,</code>). The returned list of regions depends on the service configuration and may be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>CMS</p>
         */
        public Builder relatedService(String relatedService) {
            this.putQueryParameter("relatedService", relatedService);
            this.relatedService = relatedService;
            return this;
        }

        @Override
        public ListAvailableRegionsForSyntheticsRequest build() {
            return new ListAvailableRegionsForSyntheticsRequest(this);
        } 

    } 

}
