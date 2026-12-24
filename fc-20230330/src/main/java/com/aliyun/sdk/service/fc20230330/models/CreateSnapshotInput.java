// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.fc20230330.models;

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
 * {@link CreateSnapshotInput} extends {@link TeaModel}
 *
 * <p>CreateSnapshotInput</p>
 */
public class CreateSnapshotInput extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("description")
    @com.aliyun.core.annotation.Validation(maxLength = 256)
    private String description;

    @com.aliyun.core.annotation.NameInMap("sessionId")
    @com.aliyun.core.annotation.Validation(maxLength = 64)
    private String sessionId;

    private CreateSnapshotInput(Builder builder) {
        this.description = builder.description;
        this.sessionId = builder.sessionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSnapshotInput create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    public static final class Builder {
        private String description; 
        private String sessionId; 

        private Builder() {
        } 

        private Builder(CreateSnapshotInput model) {
            this.description = model.description;
            this.sessionId = model.sessionId;
        } 

        /**
         * <p>The description of the snapshot. It cannot contain control characters and is limited to 256 UTF-8 bytes in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Snapshot for production environment</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The unique identifier of the function session.</p>
         * 
         * <strong>example:</strong>
         * <p>custom-test-session-id</p>
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public CreateSnapshotInput build() {
            return new CreateSnapshotInput(this);
        } 

    } 

}
