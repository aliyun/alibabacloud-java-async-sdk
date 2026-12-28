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
 * {@link MockSystemEventRequest} extends {@link RequestModel}
 *
 * <p>MockSystemEventRequest</p>
 */
public class MockSystemEventRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private String body;

    private MockSystemEventRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MockSystemEventRequest create() {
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
     * @return body
     */
    public String getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<MockSystemEventRequest, Builder> {
        private String regionId; 
        private String body; 

        private Builder() {
            super();
        } 

        private Builder(MockSystemEventRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.body = request.body;
        } 

        /**
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The system event to simulate, passed as a JSON object string. Specify non-empty strings for <code>product</code> (the product code), <code>name</code> (the system event name, such as <code>Instance:StateChange</code>), and <code>resourceId</code> (the associated resource identifier). Provide a non-null <code>content</code> (the event details) based on the selected event. <code>regionId</code> specifies the ID of the region associated with the event, and <code>instanceName</code> specifies the name of the associated instance.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;product&quot;:&quot;ECS&quot;,&quot;name&quot;:&quot;Instance:StateChange&quot;,&quot;resourceId&quot;:&quot;acs:ecs:cn-hangzhou:1234567890123456:instance/i-bp1a2b3c4d5e6f7g8h9&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;,&quot;instanceName&quot;:&quot;demo-instance&quot;,&quot;content&quot;:{&quot;resourceId&quot;:&quot;i-bp1a2b3c4d5e6f7g8h9&quot;,&quot;instanceName&quot;:&quot;demo-instance&quot;,&quot;state&quot;:&quot;Stopped&quot;}}</p>
         */
        public Builder body(String body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        @Override
        public MockSystemEventRequest build() {
            return new MockSystemEventRequest(this);
        } 

    } 

}
