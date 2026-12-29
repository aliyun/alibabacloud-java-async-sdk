// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.health20261215.models;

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
 * {@link ListIncidentImpactProductsRequest} extends {@link RequestModel}
 *
 * <p>ListIncidentImpactProductsRequest</p>
 */
public class ListIncidentImpactProductsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncidentId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String incidentId;

    private ListIncidentImpactProductsRequest(Builder builder) {
        super(builder);
        this.incidentId = builder.incidentId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListIncidentImpactProductsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return incidentId
     */
    public String getIncidentId() {
        return this.incidentId;
    }

    public static final class Builder extends Request.Builder<ListIncidentImpactProductsRequest, Builder> {
        private String incidentId; 

        private Builder() {
            super();
        } 

        private Builder(ListIncidentImpactProductsRequest request) {
            super(request);
            this.incidentId = request.incidentId;
        } 

        /**
         * <p>事件单号</p>
         * <p>This parameter is required.</p>
         */
        public Builder incidentId(String incidentId) {
            this.putQueryParameter("IncidentId", incidentId);
            this.incidentId = incidentId;
            return this;
        }

        @Override
        public ListIncidentImpactProductsRequest build() {
            return new ListIncidentImpactProductsRequest(this);
        } 

    } 

}
