// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link CreateFileDetectCustomEventNameRequest} extends {@link RequestModel}
 *
 * <p>CreateFileDetectCustomEventNameRequest</p>
 */
public class CreateFileDetectCustomEventNameRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EventName")
    private String eventName;

    private CreateFileDetectCustomEventNameRequest(Builder builder) {
        super(builder);
        this.eventName = builder.eventName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateFileDetectCustomEventNameRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return eventName
     */
    public String getEventName() {
        return this.eventName;
    }

    public static final class Builder extends Request.Builder<CreateFileDetectCustomEventNameRequest, Builder> {
        private String eventName; 

        private Builder() {
            super();
        } 

        private Builder(CreateFileDetectCustomEventNameRequest request) {
            super(request);
            this.eventName = request.eventName;
        } 

        /**
         * <p>The alert name.</p>
         * 
         * <strong>example:</strong>
         * <p>WebShell</p>
         */
        public Builder eventName(String eventName) {
            this.putQueryParameter("EventName", eventName);
            this.eventName = eventName;
            return this;
        }

        @Override
        public CreateFileDetectCustomEventNameRequest build() {
            return new CreateFileDetectCustomEventNameRequest(this);
        } 

    } 

}
