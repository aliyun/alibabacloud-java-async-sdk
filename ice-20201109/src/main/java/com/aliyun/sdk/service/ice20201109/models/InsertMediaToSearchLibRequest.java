// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ice20201109.models;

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
 * {@link InsertMediaToSearchLibRequest} extends {@link RequestModel}
 *
 * <p>InsertMediaToSearchLibRequest</p>
 */
public class InsertMediaToSearchLibRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImagesInput")
    private String imagesInput;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Input")
    @com.aliyun.core.annotation.Validation(required = true)
    private String input;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MediaId")
    private String mediaId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MediaType")
    private String mediaType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MsgBody")
    private String msgBody;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Namespace")
    private String namespace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SearchLibName")
    private String searchLibName;

    private InsertMediaToSearchLibRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.imagesInput = builder.imagesInput;
        this.input = builder.input;
        this.mediaId = builder.mediaId;
        this.mediaType = builder.mediaType;
        this.msgBody = builder.msgBody;
        this.namespace = builder.namespace;
        this.searchLibName = builder.searchLibName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InsertMediaToSearchLibRequest create() {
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
     * @return imagesInput
     */
    public String getImagesInput() {
        return this.imagesInput;
    }

    /**
     * @return input
     */
    public String getInput() {
        return this.input;
    }

    /**
     * @return mediaId
     */
    public String getMediaId() {
        return this.mediaId;
    }

    /**
     * @return mediaType
     */
    public String getMediaType() {
        return this.mediaType;
    }

    /**
     * @return msgBody
     */
    public String getMsgBody() {
        return this.msgBody;
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return searchLibName
     */
    public String getSearchLibName() {
        return this.searchLibName;
    }

    public static final class Builder extends Request.Builder<InsertMediaToSearchLibRequest, Builder> {
        private String regionId; 
        private String imagesInput; 
        private String input; 
        private String mediaId; 
        private String mediaType; 
        private String msgBody; 
        private String namespace; 
        private String searchLibName; 

        private Builder() {
            super();
        } 

        private Builder(InsertMediaToSearchLibRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.imagesInput = request.imagesInput;
            this.input = request.input;
            this.mediaId = request.mediaId;
            this.mediaType = request.mediaType;
            this.msgBody = request.msgBody;
            this.namespace = request.namespace;
            this.searchLibName = request.searchLibName;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The information about the image set. This parameter is supported only in IP camera scenarios. The MediaType parameter must be set to video.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;images&quot;: [
         *         &quot;oss://[example-bucket-]/[object_path-]xxx1.jpg&quot;,
         *         &quot;oss://[example-bucket-]/[object_path-]xxx2.jpg&quot;,
         *         &quot;oss://[example-bucket-]/[object_path-]xxx3.jpg&quot;,
         *         &quot;oss://[example-bucket-]/[object_path-]xxx4.jpg&quot;
         *     ]
         * }</p>
         */
        public Builder imagesInput(String imagesInput) {
            this.putQueryParameter("ImagesInput", imagesInput);
            this.imagesInput = imagesInput;
            return this;
        }

        /**
         * <p>The URL of the video, audio, or image file to be added to the library. Do not use temporary URLs, and ensure that the source file is accessible.</p>
         * <blockquote>
         * <p>Ensure that the file name is correct and the bucket is in the same region where the API is called. Otherwise, the file may not be found or the API call may fail.</p>
         * <ul>
         * <li>OSS URL (recommended): oss://[bucket name]/[file path], such as oss://[example-bucket-<strong><strong>]/[object_path-</strong></strong>].</li>
         * <li>HTTP URL: a publicly downloadable URL, such as <a href="http://example-test-****.mp4">http://example-test-****.mp4</a>.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://[example-bucket-]/[object_path-]</p>
         */
        public Builder input(String input) {
            this.putQueryParameter("Input", input);
            this.input = input;
            return this;
        }

        /**
         * <p>The ID of the media asset. The ID must be unique. If you do not specify this parameter, the system automatically generates an ID.</p>
         * 
         * <strong>example:</strong>
         * <p>411bed50018971edb60b0764a0ec6***</p>
         */
        public Builder mediaId(String mediaId) {
            this.putQueryParameter("MediaId", mediaId);
            this.mediaId = mediaId;
            return this;
        }

        /**
         * <p>The type of the media asset. Default value: video. Valid values:</p>
         * <ul>
         * <li>video: Video.</li>
         * <li>image: Image.</li>
         * <li>audio: Audio.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>video</p>
         */
        public Builder mediaType(String mediaType) {
            this.putQueryParameter("MediaType", mediaType);
            this.mediaType = mediaType;
            return this;
        }

        /**
         * <p>The information about the media asset. The value is a JSON string. Supported fields:</p>
         * <ul>
         * <li>title: the title, of the String type.</li>
         * <li>customFields: the custom fields, of the JSONObject type. This parameter cannot be modified. Supported sub-fields include intField1 of the Integer type, and strField1 and strField2 of the String type.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;title&quot;:&quot;test&quot;,&quot;customFields&quot;:{&quot;intField1&quot;:12,&quot;strField1&quot;:&quot;abc&quot;}}</p>
         */
        public Builder msgBody(String msgBody) {
            this.putQueryParameter("MsgBody", msgBody);
            this.msgBody = msgBody;
            return this;
        }

        /**
         * <p>The namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>name-1</p>
         */
        public Builder namespace(String namespace) {
            this.putQueryParameter("Namespace", namespace);
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The name of the search library. You must call the CreateSearchLib operation to create the search library in advance.</p>
         * 
         * <strong>example:</strong>
         * <p>test1</p>
         */
        public Builder searchLibName(String searchLibName) {
            this.putQueryParameter("SearchLibName", searchLibName);
            this.searchLibName = searchLibName;
            return this;
        }

        @Override
        public InsertMediaToSearchLibRequest build() {
            return new InsertMediaToSearchLibRequest(this);
        } 

    } 

}
