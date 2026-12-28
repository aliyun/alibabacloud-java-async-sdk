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
 * {@link CreateMissionResponseBody} extends {@link TeaModel}
 *
 * <p>CreateMissionResponseBody</p>
 */
public class CreateMissionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private CreateMissionResponseBody(Builder builder) {
        this.name = builder.name;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateMissionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String name; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CreateMissionResponseBody model) {
            this.name = model.name;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The name of the successfully created long-term task, which is consistent with the name in the request body.</p>
         * 
         * <strong>example:</strong>
         * <p>daily-check</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The unique identifier of the API request, which can be used to locate the call.</p>
         * 
         * <strong>example:</strong>
         * <p>6F93A7B2-51C8-4D6E-9F12-4A76CC92E30B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateMissionResponseBody build() {
            return new CreateMissionResponseBody(this);
        } 

    } 

}
