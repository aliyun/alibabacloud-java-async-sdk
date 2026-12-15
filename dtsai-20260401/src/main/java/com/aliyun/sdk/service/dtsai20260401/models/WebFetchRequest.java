// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dtsai20260401.models;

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
 * {@link WebFetchRequest} extends {@link RequestModel}
 *
 * <p>WebFetchRequest</p>
 */
public class WebFetchRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentName")
    private String agentName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeScreenshot")
    private Boolean includeScreenshot;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OutputFormat")
    private String outputFormat;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Reserved")
    private java.util.Map<String, ?> reserved;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Url")
    @com.aliyun.core.annotation.Validation(required = true)
    private String url;

    private WebFetchRequest(Builder builder) {
        super(builder);
        this.agentName = builder.agentName;
        this.includeScreenshot = builder.includeScreenshot;
        this.outputFormat = builder.outputFormat;
        this.regionId = builder.regionId;
        this.reserved = builder.reserved;
        this.url = builder.url;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static WebFetchRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentName
     */
    public String getAgentName() {
        return this.agentName;
    }

    /**
     * @return includeScreenshot
     */
    public Boolean getIncludeScreenshot() {
        return this.includeScreenshot;
    }

    /**
     * @return outputFormat
     */
    public String getOutputFormat() {
        return this.outputFormat;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return reserved
     */
    public java.util.Map<String, ?> getReserved() {
        return this.reserved;
    }

    /**
     * @return url
     */
    public String getUrl() {
        return this.url;
    }

    public static final class Builder extends Request.Builder<WebFetchRequest, Builder> {
        private String agentName; 
        private Boolean includeScreenshot; 
        private String outputFormat; 
        private String regionId; 
        private java.util.Map<String, ?> reserved; 
        private String url; 

        private Builder() {
            super();
        } 

        private Builder(WebFetchRequest request) {
            super(request);
            this.agentName = request.agentName;
            this.includeScreenshot = request.includeScreenshot;
            this.outputFormat = request.outputFormat;
            this.regionId = request.regionId;
            this.reserved = request.reserved;
            this.url = request.url;
        } 

        /**
         * <p>The name of the agent.</p>
         * 
         * <strong>example:</strong>
         * <p>codex</p>
         */
        public Builder agentName(String agentName) {
            this.putQueryParameter("AgentName", agentName);
            this.agentName = agentName;
            return this;
        }

        /**
         * <p>Specifies whether to return a screenshot of the web page. Default value: false. If you set this parameter to true to obtain a web page screenshot, you can read the screenshot by using ScreenshotBase64.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder includeScreenshot(Boolean includeScreenshot) {
            this.putQueryParameter("IncludeScreenshot", includeScreenshot);
            this.includeScreenshot = includeScreenshot;
            return this;
        }

        /**
         * <p>The output format. Valid values:</p>
         * <ul>
         * <li><p><strong>markdown</strong>: Markdown format</p>
         * </li>
         * <li><p><strong>html</strong>: HTML format</p>
         * </li>
         * <li><p><strong>text</strong>: plain text format</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>markdown</p>
         */
        public Builder outputFormat(String outputFormat) {
            this.putQueryParameter("OutputFormat", outputFormat);
            this.outputFormat = outputFormat;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Reserved. You do not need to specify this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder reserved(java.util.Map<String, ?> reserved) {
            String reservedShrink = shrink(reserved, "Reserved", "json");
            this.putQueryParameter("Reserved", reservedShrink);
            this.reserved = reserved;
            return this;
        }

        /**
         * <p>The URL of the target web page to fetch.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://xxx/projects/spring-boot">https://xxx/projects/spring-boot</a></p>
         */
        public Builder url(String url) {
            this.putQueryParameter("Url", url);
            this.url = url;
            return this;
        }

        @Override
        public WebFetchRequest build() {
            return new WebFetchRequest(this);
        } 

    } 

}
