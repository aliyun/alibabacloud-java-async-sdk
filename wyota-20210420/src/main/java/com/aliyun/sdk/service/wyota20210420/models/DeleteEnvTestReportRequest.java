// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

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
 * {@link DeleteEnvTestReportRequest} extends {@link RequestModel}
 *
 * <p>DeleteEnvTestReportRequest</p>
 */
public class DeleteEnvTestReportRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MainBizType")
    private String mainBizType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TestId")
    private String testId;

    private DeleteEnvTestReportRequest(Builder builder) {
        super(builder);
        this.mainBizType = builder.mainBizType;
        this.testId = builder.testId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteEnvTestReportRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return mainBizType
     */
    public String getMainBizType() {
        return this.mainBizType;
    }

    /**
     * @return testId
     */
    public String getTestId() {
        return this.testId;
    }

    public static final class Builder extends Request.Builder<DeleteEnvTestReportRequest, Builder> {
        private String mainBizType; 
        private String testId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteEnvTestReportRequest request) {
            super(request);
            this.mainBizType = request.mainBizType;
            this.testId = request.testId;
        } 

        /**
         * <p>The main business type.</p>
         * 
         * <strong>example:</strong>
         * <p>enterprise</p>
         */
        public Builder mainBizType(String mainBizType) {
            this.putBodyParameter("MainBizType", mainBizType);
            this.mainBizType = mainBizType;
            return this;
        }

        /**
         * <p>The ID of the environment survey report.</p>
         * 
         * <strong>example:</strong>
         * <p>123abc</p>
         */
        public Builder testId(String testId) {
            this.putBodyParameter("TestId", testId);
            this.testId = testId;
            return this;
        }

        @Override
        public DeleteEnvTestReportRequest build() {
            return new DeleteEnvTestReportRequest(this);
        } 

    } 

}
