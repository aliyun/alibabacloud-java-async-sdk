// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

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
 * {@link ListChunksResponseBody} extends {@link TeaModel}
 *
 * <p>ListChunksResponseBody</p>
 */
public class ListChunksResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("httpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Long totalCount;

    private ListChunksResponseBody(Builder builder) {
        this.code = builder.code;
        this.httpStatusCode = builder.httpStatusCode;
        this.items = builder.items;
        this.maxResults = builder.maxResults;
        this.message = builder.message;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListChunksResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String code; 
        private Integer httpStatusCode; 
        private java.util.List<Items> items; 
        private Integer maxResults; 
        private String message; 
        private String nextToken; 
        private String requestId; 
        private Boolean success; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(ListChunksResponseBody model) {
            this.code = model.code;
            this.httpStatusCode = model.httpStatusCode;
            this.items = model.items;
            this.maxResults = model.maxResults;
            this.message = model.message;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The stable result code.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The actual HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The currently published chunks. Chunks are sorted by chunkSeq within a single asset, and by assetId and chunkSeq across multiple assets.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The page size used for this request.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The description of the masking result.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The token used to retrieve the next page of results. Pass the nextToken value from the previous response to continue pagination. If the value is empty, all results have been returned.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-next-token</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request trace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>01A00000-0000-0000-0000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of chunks that match the filter conditions in the currently published generation of the asset. This parameter is returned only when assetId is specified and is not returned for cross-asset queries.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListChunksResponseBody build() {
            return new ListChunksResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListChunksResponseBody} extends {@link TeaModel}
     *
     * <p>ListChunksResponseBody</p>
     */
    public static class Location extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("boxPx")
        private java.util.List<Integer> boxPx;

        @com.aliyun.core.annotation.NameInMap("endMs")
        private Long endMs;

        @com.aliyun.core.annotation.NameInMap("figure")
        private Integer figure;

        @com.aliyun.core.annotation.NameInMap("kind")
        private String kind;

        @com.aliyun.core.annotation.NameInMap("matchedFrameMs")
        private Long matchedFrameMs;

        @com.aliyun.core.annotation.NameInMap("page")
        private Integer page;

        @com.aliyun.core.annotation.NameInMap("pageSizePx")
        private java.util.List<Integer> pageSizePx;

        @com.aliyun.core.annotation.NameInMap("paragraph")
        private Integer paragraph;

        @com.aliyun.core.annotation.NameInMap("slide")
        private Integer slide;

        @com.aliyun.core.annotation.NameInMap("startMs")
        private Long startMs;

        private Location(Builder builder) {
            this.boxPx = builder.boxPx;
            this.endMs = builder.endMs;
            this.figure = builder.figure;
            this.kind = builder.kind;
            this.matchedFrameMs = builder.matchedFrameMs;
            this.page = builder.page;
            this.pageSizePx = builder.pageSizePx;
            this.paragraph = builder.paragraph;
            this.slide = builder.slide;
            this.startMs = builder.startMs;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Location create() {
            return builder().build();
        }

        /**
         * @return boxPx
         */
        public java.util.List<Integer> getBoxPx() {
            return this.boxPx;
        }

        /**
         * @return endMs
         */
        public Long getEndMs() {
            return this.endMs;
        }

        /**
         * @return figure
         */
        public Integer getFigure() {
            return this.figure;
        }

        /**
         * @return kind
         */
        public String getKind() {
            return this.kind;
        }

        /**
         * @return matchedFrameMs
         */
        public Long getMatchedFrameMs() {
            return this.matchedFrameMs;
        }

        /**
         * @return page
         */
        public Integer getPage() {
            return this.page;
        }

        /**
         * @return pageSizePx
         */
        public java.util.List<Integer> getPageSizePx() {
            return this.pageSizePx;
        }

        /**
         * @return paragraph
         */
        public Integer getParagraph() {
            return this.paragraph;
        }

        /**
         * @return slide
         */
        public Integer getSlide() {
            return this.slide;
        }

        /**
         * @return startMs
         */
        public Long getStartMs() {
            return this.startMs;
        }

        public static final class Builder {
            private java.util.List<Integer> boxPx; 
            private Long endMs; 
            private Integer figure; 
            private String kind; 
            private Long matchedFrameMs; 
            private Integer page; 
            private java.util.List<Integer> pageSizePx; 
            private Integer paragraph; 
            private Integer slide; 
            private Long startMs; 

            private Builder() {
            } 

            private Builder(Location model) {
                this.boxPx = model.boxPx;
                this.endMs = model.endMs;
                this.figure = model.figure;
                this.kind = model.kind;
                this.matchedFrameMs = model.matchedFrameMs;
                this.page = model.page;
                this.pageSizePx = model.pageSizePx;
                this.paragraph = model.paragraph;
                this.slide = model.slide;
                this.startMs = model.startMs;
            } 

            /**
             * <p>The left, top, right, and bottom boundaries relative to the upper-left corner of the page. This parameter is omitted if the image cannot be located.</p>
             * 
             * <strong>example:</strong>
             * <p>[50,80,850,620]</p>
             */
            public Builder boxPx(java.util.List<Integer> boxPx) {
                this.boxPx = boxPx;
                return this;
            }

            /**
             * <p>The start time in milliseconds relative to the beginning of the original media.</p>
             * 
             * <strong>example:</strong>
             * <p>768000</p>
             */
            public Builder endMs(Long endMs) {
                this.endMs = endMs;
                return this;
            }

            /**
             * <p>The sequence number of the image at the corresponding location, starting from 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder figure(Integer figure) {
                this.figure = figure;
                return this;
            }

            /**
             * <p>page indicates a page, slide indicates a slide, paragraph indicates a paragraph, image indicates a full image, and time indicates a time interval.</p>
             * 
             * <strong>example:</strong>
             * <p>page</p>
             */
            public Builder kind(String kind) {
                this.kind = kind;
                return this;
            }

            /**
             * <p>The time in milliseconds of the video frame matched by visual search.</p>
             * 
             * <strong>example:</strong>
             * <p>754000</p>
             */
            public Builder matchedFrameMs(Long matchedFrameMs) {
                this.matchedFrameMs = matchedFrameMs;
                return this;
            }

            /**
             * <p>The page number starting from 1. This parameter is returned only when kind is set to page.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder page(Integer page) {
                this.page = page;
                return this;
            }

            /**
             * <p>The width and height of the page in pixels. This parameter is omitted if the page cannot be located.</p>
             * 
             * <strong>example:</strong>
             * <p>[1200,1600]</p>
             */
            public Builder pageSizePx(java.util.List<Integer> pageSizePx) {
                this.pageSizePx = pageSizePx;
                return this;
            }

            /**
             * <p>The paragraph number starting from 1. This parameter is returned only when kind is set to paragraph.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder paragraph(Integer paragraph) {
                this.paragraph = paragraph;
                return this;
            }

            /**
             * <p>The slide number starting from 1. This parameter is returned only when kind is set to slide.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder slide(Integer slide) {
                this.slide = slide;
                return this;
            }

            /**
             * <p>The start time in milliseconds relative to the beginning of the original media.</p>
             * 
             * <strong>example:</strong>
             * <p>750000</p>
             */
            public Builder startMs(Long startMs) {
                this.startMs = startMs;
                return this;
            }

            public Location build() {
                return new Location(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListChunksResponseBody} extends {@link TeaModel}
     *
     * <p>ListChunksResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("assetId")
        private String assetId;

        @com.aliyun.core.annotation.NameInMap("chunkSeq")
        private Integer chunkSeq;

        @com.aliyun.core.annotation.NameInMap("chunkSize")
        private Integer chunkSize;

        @com.aliyun.core.annotation.NameInMap("chunkToken")
        private String chunkToken;

        @com.aliyun.core.annotation.NameInMap("chunkType")
        private String chunkType;

        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("contentSource")
        private String contentSource;

        @com.aliyun.core.annotation.NameInMap("createdAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("fileName")
        private String fileName;

        @com.aliyun.core.annotation.NameInMap("location")
        private Location location;

        @com.aliyun.core.annotation.NameInMap("mediaToken")
        private String mediaToken;

        @com.aliyun.core.annotation.NameInMap("sourceLocation")
        private String sourceLocation;

        @com.aliyun.core.annotation.NameInMap("titlePath")
        private String titlePath;

        @com.aliyun.core.annotation.NameInMap("updatedAt")
        private String updatedAt;

        private Items(Builder builder) {
            this.assetId = builder.assetId;
            this.chunkSeq = builder.chunkSeq;
            this.chunkSize = builder.chunkSize;
            this.chunkToken = builder.chunkToken;
            this.chunkType = builder.chunkType;
            this.content = builder.content;
            this.contentSource = builder.contentSource;
            this.createdAt = builder.createdAt;
            this.enabled = builder.enabled;
            this.fileName = builder.fileName;
            this.location = builder.location;
            this.mediaToken = builder.mediaToken;
            this.sourceLocation = builder.sourceLocation;
            this.titlePath = builder.titlePath;
            this.updatedAt = builder.updatedAt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return assetId
         */
        public String getAssetId() {
            return this.assetId;
        }

        /**
         * @return chunkSeq
         */
        public Integer getChunkSeq() {
            return this.chunkSeq;
        }

        /**
         * @return chunkSize
         */
        public Integer getChunkSize() {
            return this.chunkSize;
        }

        /**
         * @return chunkToken
         */
        public String getChunkToken() {
            return this.chunkToken;
        }

        /**
         * @return chunkType
         */
        public String getChunkType() {
            return this.chunkType;
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return contentSource
         */
        public String getContentSource() {
            return this.contentSource;
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return fileName
         */
        public String getFileName() {
            return this.fileName;
        }

        /**
         * @return location
         */
        public Location getLocation() {
            return this.location;
        }

        /**
         * @return mediaToken
         */
        public String getMediaToken() {
            return this.mediaToken;
        }

        /**
         * @return sourceLocation
         */
        public String getSourceLocation() {
            return this.sourceLocation;
        }

        /**
         * @return titlePath
         */
        public String getTitlePath() {
            return this.titlePath;
        }

        /**
         * @return updatedAt
         */
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public static final class Builder {
            private String assetId; 
            private Integer chunkSeq; 
            private Integer chunkSize; 
            private String chunkToken; 
            private String chunkType; 
            private String content; 
            private String contentSource; 
            private String createdAt; 
            private Boolean enabled; 
            private String fileName; 
            private Location location; 
            private String mediaToken; 
            private String sourceLocation; 
            private String titlePath; 
            private String updatedAt; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.assetId = model.assetId;
                this.chunkSeq = model.chunkSeq;
                this.chunkSize = model.chunkSize;
                this.chunkToken = model.chunkToken;
                this.chunkType = model.chunkType;
                this.content = model.content;
                this.contentSource = model.contentSource;
                this.createdAt = model.createdAt;
                this.enabled = model.enabled;
                this.fileName = model.fileName;
                this.location = model.location;
                this.mediaToken = model.mediaToken;
                this.sourceLocation = model.sourceLocation;
                this.titlePath = model.titlePath;
                this.updatedAt = model.updatedAt;
            } 

            /**
             * <p>The asset to which the chunk belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>asset-001</p>
             */
            public Builder assetId(String assetId) {
                this.assetId = assetId;
                return this;
            }

            /**
             * <p>The logical sequence number starting from 1 within the published asset. Re-chunking may change the sequence number. You must pass back the chunkToken of this item when editing.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder chunkSeq(Integer chunkSeq) {
                this.chunkSeq = chunkSeq;
                return this;
            }

            /**
             * <p>The number of UTF-16 code units in the chunk content, following the ChunkSize metric of EB.</p>
             * 
             * <strong>example:</strong>
             * <p>512</p>
             */
            public Builder chunkSize(Integer chunkSize) {
                this.chunkSize = chunkSize;
                return this;
            }

            /**
             * <p>The opaque token that must be passed back exactly as received during updates. The token is validated against the current published results at the beginning of the request. An error is returned if the token has expired. The token does not track new concurrently published results after a simple start or stop operation. Do not parse or generate this token.</p>
             * 
             * <strong>example:</strong>
             * <p>ct-0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
             */
            public Builder chunkToken(String chunkToken) {
                this.chunkToken = chunkToken;
                return this;
            }

            /**
             * <p>TEXT indicates body text, IMAGE indicates a standalone image or an image in a document, and AUDIO and VIDEO indicate audio and video clips.</p>
             * 
             * <strong>example:</strong>
             * <p>IMAGE</p>
             */
            public Builder chunkType(String chunkType) {
                this.chunkType = chunkType;
                return this;
            }

            /**
             * <p>The content of the currently published chunk.</p>
             * 
             * <strong>example:</strong>
             * <p>Welcome to the product</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>OCR indicates recognized text, CAPTION indicates an image caption, OCR_AND_CAPTION indicates a combination of both, ASR indicates transcription, SUBTITLE indicates a subtitle, MIXED indicates multiple sources, and NONE indicates no text.</p>
             * 
             * <strong>example:</strong>
             * <p>OCR</p>
             */
            public Builder contentSource(String contentSource) {
                this.contentSource = contentSource;
                return this;
            }

            /**
             * <p>The creation time in ISO 8601 UTC format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-27T02:00:00Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>Disabled chunks are not included in searches. Administrative permissions are still required for chunk O&amp;M queries.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The name of the original file corresponding to the published chunk.</p>
             * 
             * <strong>example:</strong>
             * <p>guide.pdf</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The document page number, paragraph, full image, or the start and end time of the audio or video.</p>
             */
            public Builder location(Location location) {
                this.location = location;
                return this;
            }

            /**
             * <p>The token is valid for 15 minutes. Users with the agentcore:GetChunkMediaUrl permission on the target knowledge base can pass this token exactly as received to GetChunkMediaUrl to obtain the signed media URL for the chunk. Query again if the token expires.</p>
             * 
             * <strong>example:</strong>
             * <p>mt-example</p>
             */
            public Builder mediaToken(String mediaToken) {
                this.mediaToken = mediaToken;
                return this;
            }

            /**
             * <p>The location in the original file, following the EB format, such as p.3 for PDF, s.2 for PPT, or the worksheet name for spreadsheets. The old location is not returned if manual editing invalidates the mapping.</p>
             * 
             * <strong>example:</strong>
             * <p>p.3</p>
             */
            public Builder sourceLocation(String sourceLocation) {
                this.sourceLocation = sourceLocation;
                return this;
            }

            /**
             * <p>The hierarchical title path where the chunk is located. This parameter is not returned if the location cannot be determined.</p>
             * 
             * <strong>example:</strong>
             * <p>Product Guide &gt; Configuration</p>
             */
            public Builder titlePath(String titlePath) {
                this.titlePath = titlePath;
                return this;
            }

            /**
             * <p>The creation time in ISO 8601 UTC format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-27T02:05:00Z</p>
             */
            public Builder updatedAt(String updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
